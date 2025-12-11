package com.mycompany.unidad_6;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        menuPrincipal();
    }

    private static void menuPrincipal() {
        int opcion = 0;

        do {
            System.out.println("\n" + "=".repeat(40));
            System.out.println(" ️ Mi coleccion digital de armas ");
            System.out.println("1. Agregar elemento");
            System.out.println("2. Mostrar coleccion completa");
            System.out.println("3. Buscar elemento por nombre");
            System.out.println("4. Mostrar datos binarios (por ID)");
            System.out.println("5. Salir");
            System.out.println("=".repeat(40));

            try {
                System.out.print("Elige una opcion: ");
                opcion = scanner.nextInt();
                scanner.nextLine();
                switch (opcion) {
                    case 1:
                        agregarElemento();
                        break;
                    case 2:
                        mostrarColeccionCompleta();
                        break;
                    case 3:
                        buscarElemento();
                        break;
                    case 4:
                        mostrarDatosBinariosPorId();
                        break;
                    case 5:
                        System.out.println("\n Adios ");
                        break;
                    default:
                        System.out.println("Opcion no valida elige un numero del 1 al 5");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error de entrada introduce el numero denuevo");
                scanner.nextLine();
                opcion = 0;
            } finally {
                System.out.println(" Operacion finalizada ");
            }
        } while (opcion != 5);
    }

    private static void agregarElemento() {
        System.out.println("\n Agregar arma ");

        int id = ColeccionManager.obtenerSiguienteId();
        Arma arma = new Arma();
        arma.setId(id);

        boolean datosValidos = false;
        while (!datosValidos) {
            try {
                System.out.print("Nombre del arma: ");
                String nombre = scanner.nextLine().trim();

                if (nombre.isEmpty()) {
                    throw new IllegalArgumentException("El nombre no puede estar vacio");
                }
                arma.setNombre(nombre);

                System.out.print("Rareza (1-5): ");
                int rareza = scanner.nextInt();
                scanner.nextLine();
                arma.setRareza(ColeccionManager.validarRareza(rareza));

                System.out.print("Tipo (Espada/Arco/Lanza/Catalizador/Mandoble): ");
                arma.setTipo(scanner.nextLine().trim());
                System.out.print("Material de Ascension: ");
                arma.setMaterial(scanner.nextLine().trim());
                System.out.print("Nivel Base (Ej: 1.0): ");
                arma.setNivelBase(scanner.nextFloat());
                System.out.print("Ataque Base (Ej: 46.0): ");
                arma.setAtaqueBase(scanner.nextFloat());
                System.out.print("Sub-Estadística (Ej: 12.0): ");
                arma.setSubStat(scanner.nextFloat());
                scanner.nextLine();

                datosValidos = true;
            } catch (InputMismatchException e) {
                System.out.println("Error introduce un numero valido");
                scanner.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println("Error de validacion: " + e.getMessage());
            }
        }
        if (datosValidos) {
            ColeccionManager.guardarDatosTexto(arma);
            ColeccionManager.guardarDatosBinario(arma);
            System.out.println("\n Elemento '" + arma.getNombre() + "' agregado correctamente con ID: " + arma.getId());
        }
    }

    private static void mostrarColeccionCompleta() {
        System.out.println("\n Coleccion de armas ");
        List<Arma> coleccion = ColeccionManager.leerColeccionTexto();

        if (coleccion.isEmpty()) {
            System.out.println("La colección esta vacia");
        } else {
            System.out.println("ID | Nombre | Detalles");
            System.out.println("-".repeat(70));
            for (Arma arma : coleccion) {
                System.out.println(arma.toString());
            }
        }
    }

    private static void buscarElemento() {
        System.out.println("\n Buscar Elementos");
        System.out.print("Introduce el nombre: ");
        String nombreBusqueda = scanner.nextLine().trim();

        if (nombreBusqueda.isEmpty()) {
            System.out.println("Busqueda cancelada");
            return;
        }

        List<Arma> coleccion = ColeccionManager.leerColeccionTexto();
        List<Arma> resultados = new ArrayList<>();

        for (Arma arma : coleccion) {
            if (arma.getNombre().toLowerCase().contains(nombreBusqueda.toLowerCase())) {
                resultados.add(arma);
            }
        }

        if (resultados.isEmpty()) {
            System.out.println("No se encontraron elementos que coincidan con '" + nombreBusqueda);
        } else {
            System.out.println("\n Resultados de la busqueda para '" + nombreBusqueda);
            for (Arma arma : resultados) {
                System.out.println(arma.toString());
            }
        }
    }

    private static void mostrarDatosBinariosPorId() {
        System.out.println("\n Mostrar estadistica del arma");
        System.out.print("Introduce el ID del arma (Ej: 1): ");

        try {
            int idBusqueda = scanner.nextInt();
            scanner.nextLine();
            ColeccionManager.leerDatosBinarios(idBusqueda);
        } catch (InputMismatchException e) {
            System.out.println("Error el ID debe ser un numero entero");
            scanner.nextLine();
        }
    }
}
