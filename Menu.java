import java.util.Scanner;

public class Menu {
    static Scanner sc = new Scanner(System.in);
    static ordenamiento ord = new ordenamiento();

    public static void main(String[] args) {
        datos[] Pokemon = inicializarPokemones();
        boolean continuarPrograma = true;

        while (continuarPrograma) {
            menu(Pokemon);
            continuarPrograma = preguntarVolverAlMenu();
        }

        sc.close();
        System.out.println("Programa finalizado.");
    }

    private static boolean preguntarVolverAlMenu() {
        boolean respuestaValida = false;

        while (!respuestaValida) {
            System.out.println("\n**********¿Desea Volver al menú principal?**********");
            System.out.println("1 = Sí");
            System.out.println("2 = No (salir)");
            System.out.print("Seleccione una opción: ");

            try {
                String respuesta = sc.nextLine().trim();

                if (respuesta.equals("1")) {
                    respuestaValida = true;
                    return true; // Volver al menú
                } else if (respuesta.equals("2")) {
                    respuestaValida = true;
                    return false; // Salir del programa
                } else {
                    System.out.println("Error: Opción inválida. Intente de nuevo.");
                }
            } catch (Exception e) {
                System.out.println("Error: Entrada inválida. Intente de nuevo.");
                sc.nextLine(); // Limpiar el buffer
            }
        }

        return false;
    }

    public static datos[] inicializarPokemones() {
        datos[] Pokemon = new datos[40];
        Pokemon[0] = new datos(1, "Pikachu", 4, 55, 40);
        Pokemon[1] = new datos(2, "Charizard", 2, 90, 80);
        Pokemon[2] = new datos(3, "Blastoise", 1, 85, 100);
        Pokemon[3] = new datos(4, "Venusaur", 3, 82, 83);
        Pokemon[4] = new datos(5, "Dragonite", 4, 100, 95);
        Pokemon[5] = new datos(6, "Arcanine", 2, 95, 80);
        Pokemon[6] = new datos(7, "Lapras", 1, 85, 95);
        Pokemon[7] = new datos(8, "Gyarados", 1, 95, 79);
        Pokemon[8] = new datos(9, "Snorlax", 3, 90, 65);
        Pokemon[9] = new datos(10, "Gengar", 4, 65, 60);
        Pokemon[10] = new datos(11, "Machamp", 3, 90, 80);
        Pokemon[11] = new datos(12, "Alakazam", 4, 55, 45);
        Pokemon[12] = new datos(13, "Onix", 1, 45, 100);
        Pokemon[13] = new datos(14, "Jolteon", 4, 65, 60);
        Pokemon[14] = new datos(15, "Flareon", 2, 95, 60);
        Pokemon[15] = new datos(16, "Vaporeon", 1, 65, 60);
        Pokemon[16] = new datos(17, "Scyther", 3, 90, 75);
        Pokemon[17] = new datos(18, "Pidgeot", 4, 80, 75);
        Pokemon[18] = new datos(19, "Nidoking", 2, 90, 77);
        Pokemon[19] = new datos(20, "Nidoqueen", 1, 85, 87);
        Pokemon[20] = new datos(21, "Typhlosion", 2, 90, 78);
        Pokemon[21] = new datos(22, "Feraligatr", 1, 95, 95);
        Pokemon[22] = new datos(23, "Meganium", 3, 82, 95);
        Pokemon[23] = new datos(24, "Houndoom", 2, 85, 55);
        Pokemon[24] = new datos(25, "Steelix", 1, 75, 100);
        Pokemon[25] = new datos(26, "Crobat", 4, 80, 80);
        Pokemon[26] = new datos(27, "Heracross", 3, 95, 75);
        Pokemon[27] = new datos(28, "Blaziken", 2, 95, 70);
        Pokemon[28] = new datos(29, "Sceptile", 3, 85, 65);
        Pokemon[29] = new datos(30, "Swampert", 1, 95, 90);
        Pokemon[30] = new datos(31, "Gardevoir", 4, 65, 65);
        Pokemon[31] = new datos(32, "Aggron", 1, 90, 100);
        Pokemon[32] = new datos(33, "Flygon", 4, 90, 80);
        Pokemon[33] = new datos(34, "Metagross", 1, 100, 100);
        Pokemon[34] = new datos(35, "Salamence", 4, 100, 80);
        Pokemon[35] = new datos(36, "Luxray", 4, 95, 79);
        Pokemon[36] = new datos(37, "Torterra", 3, 90, 95);
        Pokemon[37] = new datos(38, "Infernape", 2, 90, 71);
        Pokemon[38] = new datos(39, "Empoleon", 1, 86, 88);
        Pokemon[39] = new datos(40, "Lucario", 3, 95, 70);

        return Pokemon;
    }

    public static void menu(datos[] Pokemon) {
        System.out.println("\n**********Bienvenido al sistema de almacenamiento de Pokemones**********");
        System.out.println("Ingrese que desea realizar: ");
        System.out.println("1. Mostrar Pokemones");
        System.out.println("2. Ordenar y Buscar");
        System.out.println("3. Jugar torneo");
        System.out.print("Seleccione una opción: ");

        try {
            String sel = sc.nextLine();
            switch (sel) {
                case "1":
                    mostrar(Pokemon);
                    break;
                case "2":
                    // Llama al menú secundario de ordenamiento y búsqueda
                    ord.controlarOperacion(Pokemon);
                    break;
                case "3":
                    combates torneo = new combates();
                    torneo.jugar(Pokemon);
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } catch (Exception e) {
            System.out.println("Error: Entrada inválida. Intente de nuevo.");
            sc.nextLine(); // Limpiar el buffer
        }
    }

    public static void mostrar(datos[] pokemon) {
        System.out.println("\n============== POKÉMON ALMACENADOS ==============");

        // Encabezados de tabla
        System.out.printf("%-5s %-15s %-10s %-8s %-8s\n",
                "ID", "Nombre", "Tipo", "Ataque", "Defensa");
        System.out.println("--------------------------------------------------");

        for (int x = 0; x < pokemon.length; x++) {
            if (pokemon[x] == null)
                continue;

            String tipo = "";
            switch (pokemon[x].getTipo()) {
                case 1:
                    tipo = "Agua";
                    break;
                case 2:
                    tipo = "Fuego";
                    break;
                case 3:
                    tipo = "Planta";
                    break;
                case 4:
                    tipo = "Eléctrico";
                    break;
                default:
                    tipo = "Desconocido";
                    break;
            }

            // Cada fila con columnas alineadas
            System.out.printf("%-5d %-15s %-10s %-8d %-8d\n",
                    pokemon[x].getId(),
                    pokemon[x].getNombre(),
                    tipo,
                    pokemon[x].getAtaque(),
                    pokemon[x].getDefensa());
        }

        System.out.println("==================================================");
    }
}
