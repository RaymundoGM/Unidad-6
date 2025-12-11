package com.mycompany.unidad_6;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ColeccionManager {

    private static final String archivo_texto = "armas_coleccion.txt";
    private static final String archivo_binario = "armas_estadisticas.bin";

    public static int obtenerSiguienteId() {
        int maxId = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(archivo_texto))) {
            String linea;

            br.readLine();

            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) {
                    continue;
                }

                try {
                    String[] campos = linea.split("\\|");
                    maxId = Math.max(maxId, Integer.parseInt(campos[0].trim()));
                } catch (NumberFormatException e) {
                    System.err.println("Error ID: " + e.getMessage());
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("️Archivo de texto no encontrado se creara uno nuevo");
        } catch (IOException e) {
            System.err.println("Error al leer el archivo: " + e.getMessage());
        }

        return maxId + 1;
    }

    public static void guardarDatosTexto(Arma arma) {
        File file = new File(archivo_texto);
        boolean existe = file.exists();

        try (PrintWriter pw = new PrintWriter(new FileWriter(file, true))) {

            if (!existe || file.length() == 0) {
                pw.println("ID|Nombre|Rareza|Tipo|Material");
            }

            pw.printf("%d|%s|%d|%s|%s%n", arma.getId(), arma.getNombre(), arma.getRareza(), arma.getTipo(), arma.getMaterial());
        } catch (IOException e) {
            System.err.println("Error al guardar los datos: " + e.getMessage());
        }
    }

    public static void guardarDatosBinario(Arma arma) {
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(archivo_binario, true))) {
            dos.writeInt(arma.getId());
            dos.writeFloat(arma.getNivelBase());
            dos.writeFloat(arma.getAtaqueBase());
            dos.writeFloat(arma.getSubStat());

        } catch (IOException e) {
            System.err.println("Error al escribir el archivo binario: " + e.getMessage());
        }
    }

    public static List<Arma> leerColeccionTexto() {
        List<Arma> coleccion = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(archivo_texto))) {
            String linea;

            br.readLine();

            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) {
                    continue;
                }

                String[] campos = linea.split("\\|");

                Arma arma = new Arma();
                arma.setId(Integer.parseInt(campos[0].trim()));
                arma.setNombre(campos[1].trim());

                try {
                    arma.setRareza(Integer.parseInt(campos[2].trim()));
                } catch (NumberFormatException e) {
                    arma.setRareza(0);
                }

                arma.setTipo(campos[3].trim());
                arma.setMaterial(campos[4].trim());

                coleccion.add(arma);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado");
        } catch (IOException e) {
            System.err.println("Error de lectura o escritura: " + e.getMessage());
        }
        return coleccion;
    }

    public static void leerDatosBinarios(int idBusqueda) {
        System.out.println("\n--- Estadisticas Binarias ID: " + idBusqueda + ") ---");
        boolean encontrado = false;

        try (DataInputStream dis = new DataInputStream(new FileInputStream(archivo_binario))) {

            while (true) {
                try {
                    int id = dis.readInt();
                    float nivel = dis.readFloat();
                    float ataque = dis.readFloat();
                    float subStat = dis.readFloat();

                    if (id == idBusqueda) {
                        System.out.println("ID: " + id);
                        System.out.printf("Nivel Base: %.2f%n", nivel);
                        System.out.printf("Ataque Base: %.2f%n", ataque);
                        System.out.printf("Estadistica: %.2f%n", subStat);
                        encontrado = true;
                        break;
                    }
                } catch (EOFException e) {
                    break;
                }
            }

            if (!encontrado) {
                System.out.println("No se encontraron estadísticas para el ID: " + idBusqueda);
            }

        } catch (FileNotFoundException e) {
            System.out.println("Archivo binario '" + archivo_binario + "' no encontrado");
        } catch (IOException e) {
            System.err.println("Error al leer el archivo binario: " + e.getMessage());
        }
    }

    public static int validarRareza(int rareza) throws IllegalArgumentException {
        if (rareza < 1 || rareza > 5) {
            throw new IllegalArgumentException("El numero debe de ser entre 1 y 5");
        }
        return rareza;
    }
}
