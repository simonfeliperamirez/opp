/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.citiesmodule;

import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CitiesModule {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Cities> lista = new ArrayList<>();

    public static void main(String[] args) {

        int opcion;

        do {

           
                   System.out.println("\n===== MENÚ PRINCIPAL =====");
            System.out.println("1. Módulo Cities");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = sc.nextInt();

            switch (opcion) {

                case 1 -> submenuCities();

                case 0 -> System.out.println("Programa finalizado.");

                default -> System.out.println("Opción inválida.");
            }

        } while (opcion != 0);
    }

    public static void submenuCities() {

        int op;

        do {

            System.out.println("\n===== SUBMENÚ CITIES =====");
            System.out.println("1. Registrar ciudad");
            System.out.println("2. Listar ciudades");
            System.out.println("3. Buscar ciudad");
            System.out.println("4. Actualizar ciudad");
            System.out.println("5. Eliminar ciudad");
            System.out.println("0. Volver");

            System.out.print("Seleccione: ");
            op = sc.nextInt();

            switch (op) {

                case 1:
                    registrar();
                    break;

                case 2:
                    listar();
                    break;

                case 3:
                    buscar();
                    break;

                case 4:
                    actualizar();
                    break;

                case 5:
                    eliminar();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (op != 0);
    }

    public static void registrar() {

        System.out.print("ID: ");
        int id = sc.nextInt();

        sc.nextLine();

        for (Cities c : lista) {

            if (c.getId() == id) {

                System.out.println("El ID ya existe.");
                return;
            }
        }

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Código: ");
        String codigo = sc.nextLine();

        for (Cities c : lista) {

            if (c.getCode().equalsIgnoreCase(codigo)) {

                System.out.println("El código ya existe.");
                return;
            }
        }

        System.out.print("Abreviatura: ");
        String abreviatura = sc.nextLine();

        System.out.print("País: ");
        String pais = sc.nextLine();

        System.out.print("Latitud: ");
        double latitud = sc.nextDouble();

        System.out.print("Longitud: ");
        double longitud = sc.nextDouble();

        sc.nextLine();

        System.out.print("Estado: ");
        String estado = sc.nextLine();

        DateTimeFormatter formato =
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        String creado = LocalDateTime.now().format(formato);
        String actualizado = creado;

        Cities ciudad = new Cities(
                id,
                nombre,
                codigo,
                abreviatura,
                pais,
                latitud,
                longitud,
                estado,
                creado,
                actualizado
        );

        lista.add(ciudad);

        System.out.println("Ciudad registrada correctamente.");
    }

    public static void listar() {

        if (lista.isEmpty()) {

            System.out.println("No hay ciudades registradas.");
            return;
        }

        for (Cities ciudad : lista) {

            System.out.println(ciudad);
            System.out.println("----------------------------");
        }
    }

    public static void buscar() {

        System.out.print("Ingrese el ID: ");
        int id = sc.nextInt();

        for (Cities ciudad : lista) {

            if (ciudad.getId() == id) {

                System.out.println(ciudad);
                return;
            }
        }

        System.out.println("Ciudad no encontrada.");
    }

    public static void actualizar() {

        System.out.print("Ingrese el ID a actualizar: ");
        int id = sc.nextInt();

        sc.nextLine();

        for (Cities ciudad : lista) {

            if (ciudad.getId() == id) {

                System.out.print("Nuevo nombre: ");
                ciudad.setName(sc.nextLine());

                System.out.print("Nuevo país: ");
                ciudad.setCountry(sc.nextLine());

                System.out.print("Nuevo estado: ");
                ciudad.setStatus(sc.nextLine());

                DateTimeFormatter formato =
                        DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

                ciudad.setUpdatedAt(
                        LocalDateTime.now().format(formato)
                );

                System.out.println("Ciudad actualizada correctamente.");

                return;
            }
        }

        System.out.println("Ciudad no encontrada.");
    }

    public static void eliminar() {

        System.out.print("Ingrese el ID a eliminar: ");
        int id = sc.nextInt();

        for (int i = 0; i < lista.size(); i++) {

            if (lista.get(i).getId() == id) {

                lista.remove(i);

                System.out.println("Ciudad eliminada correctamente.");

                return;
            }
        }

        System.out.println("Ciudad no encontrada.");
    }
}