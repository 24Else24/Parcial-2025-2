public class ordenamiento {

    public void ordenarataque(datos[] ataque) {
        // sistema para ordenar ataque de m
        // Recorre desde el inicio hasta el penúltimo elemento
        for (int i = 0; i < ataque.length - 1; i++) {
            // Asume que el elemento actual es el máximo
            int max_idx = i;

            // Busca el elemento con mayor ataque desde la posición i+1 hasta el final
            for (int j = i + 1; j < ataque.length; j++) {
                // Verifica que ambos elementos existan antes de comparar
                if (ataque[j] != null && ataque[max_idx] != null) {
                    // Si el ataque del elemento j es mayor que el máximo encontrado
                    if (ataque[j].getAtaque() > ataque[max_idx].getAtaque()) {
                        // Actualiza el índice del máximo
                        max_idx = j;
                    }
                }
            }

            // Intercambia el elemento en posición i con el máximo encontrado
            datos temp = ataque[i];
            ataque[i] = ataque[max_idx];
            ataque[max_idx] = temp;
        }
    }

    public void ordenardefensa(datos[] defensa) {
        // metodo para ordenar por defensa usando insercion
        // Comienza desde el segundo elemento (índice 1)
        for (int i = 1; i < defensa.length; i++) {
            // Elemento actual a insertar
            datos key = defensa[i];

            // Si el elemento es null, lo salta
            if (key == null)
                continue;

            // Posición anterior
            int j = i - 1;

            // Mueve elementos mayores una posición a la derecha
            // Continúa mientras j >= 0 y el elemento anterior existe y es menor que key
            while (j >= 0 && defensa[j] != null && defensa[j].getDefensa() < key.getDefensa()) {
                // Mueve el elemento a la derecha
                defensa[j + 1] = defensa[j];
                j--;
            }

            // Inserta el elemento en su posición correcta
            defensa[j + 1] = key;
        }
    }

    public datos buscarPorId(datos[] pokemon) {
        // metodo para buscar por id al pokemon
        // Solicita el ID al usuario
        System.out.print("Ingrese el ID del pokemon a buscar: ");
        System.out.print("Seleccione una opción: ");
        try {
            // Lee la entrada del usuario
            int id = Integer.parseInt(Menu.sc.nextLine());

            // Recorre el arreglo buscando un pokemon con ese ID
            for (int i = 0; i < pokemon.length; i++) {
                // Verifica que el pokemon exista y que coincida el ID
                if (pokemon[i] != null && pokemon[i].getId() == id) {
                    // Retorna el pokemon encontrado
                    return pokemon[i];
                }
            }
            // Si no encuentra nada, imprime mensaje de error
            System.out.println("Error: Pokemon con ID " + id + " no encontrado.");
            return null;
        } catch (NumberFormatException e) {
            // Si la entrada no es un número válido
            System.out.println("Error: Debe ingresar un número válido.");
            return null;
        } catch (Exception e) {
            // Captura cualquier otra excepción
            System.out.println("Error: Entrada inválida.");
            return null;
        }
    }

    public datos buscarPorNombre(datos[] pokemon) {
        // metodo para buscar por nombre al pokemon
        // Solicita el nombre al usuario
        System.out.print("Ingrese el nombre del pokemon a buscar: ");
        try {
            // Lee la entrada del usuario
            String nombre = Menu.sc.nextLine().trim();

            // Verifica que el nombre no esté vacío
            if (nombre.isEmpty()) {
                System.out.println("Error: El nombre no puede estar vacío.");
                return null;
            }

            // Recorre el arreglo buscando un pokemon con ese nombre
            for (int i = 0; i < pokemon.length; i++) {
                // Verifica que el pokemon exista y compara nombres (ignora mayúsculas)
                if (pokemon[i] != null && pokemon[i].getNombre().equalsIgnoreCase(nombre)) {
                    // Retorna el pokemon encontrado
                    return pokemon[i];
                }
            }
            // Si no encuentra nada, imprime mensaje de error
            System.out.println("Error: Pokemon con nombre '" + nombre + "' no encontrado.");
            return null;
        } catch (Exception e) {
            // Captura cualquier excepción
            System.out.println("Error: Entrada inválida.");
            return null;
        }
    }

    private void mostrarPokemon(datos pokemon) {
        // muertre el pokemn si fue encontrado
        // Verifica que el pokemon no sea null
        if (pokemon == null) {
            return; // No hace nada si es null (el error ya fue reportado)
        }

        // Convierte el tipo de número a texto
        String tipo = "";
        switch (pokemon.getTipo()) {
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

        // Imprime el pokemon encontrado con formato
        System.out.println("\n============== POKEMON ENCONTRADO ==============");
        System.out.printf("ID: %d\n", pokemon.getId());
        System.out.printf("Nombre: %s\n", pokemon.getNombre());
        System.out.printf("Tipo: %s\n", tipo);
        System.out.printf("Ataque: %d\n", pokemon.getAtaque());
        System.out.printf("Defensa: %d\n", pokemon.getDefensa());
        System.out.println("==================================================\n");
    }

    public void controlarOperacion(datos[] pokemon) {
        // menusito secundario para ordenar y buscar, que es llamado desde el menu
        // principal
        boolean salir = false;
        // Loop hasta que el usuario elija salir
        while (!salir) {
            System.out.println("\n========== MENÚ SECUNDARIO - ORDENAR Y BUSCAR ==========");
            System.out.println("1. Ordenar por Ataque");
            System.out.println("2. Ordenar por Defensa");
            System.out.println("3. Buscar por ID");
            System.out.println("4. Buscar por Nombre");
            System.out.println("5. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            try {
                // Lee la opción del usuario
                String opcion = Menu.sc.nextLine();

                switch (opcion) {
                    case "1":
                        // Ordena por ataque
                        ordenarataque(pokemon);
                        System.out.println("✓ Pokemones ordenados por ataque (mayor a menor).");
                        Menu.mostrar(pokemon);
                        esperarParaVolver();
                        break;
                    case "2":
                        // Ordena por defensa
                        ordenardefensa(pokemon);
                        System.out.println("✓ Pokemones ordenados por defensa (mayor a menor).");
                        Menu.mostrar(pokemon);
                        esperarParaVolver();
                        break;
                    case "3":
                        // Busca por ID
                        datos encontradoId = buscarPorId(pokemon);
                        mostrarPokemon(encontradoId);
                        esperarParaVolver();
                        break;
                    case "4":
                        // Busca por nombre
                        datos encontradoNombre = buscarPorNombre(pokemon);
                        mostrarPokemon(encontradoNombre);
                        esperarParaVolver();
                        break;
                    case "5":
                        // Salir al menú principal
                        System.out.println("Volviendo al menú principal...");
                        salir = true;
                        break;
                    default:
                        System.out.println("Error: Opción inválida. Intente de nuevo.");
                }
            } catch (Exception e) {
                // Captura cualquier excepción
                System.out.println("Error: Entrada inválida. Intente de nuevo.");
            }
        }
    }

    private void esperarParaVolver() {
        // pa volver al menu anterior
        try {
            System.out.println("Presiona Enter para volver al menú anterior...");
            Menu.sc.nextLine();
        } catch (Exception e) {
            System.out.println("Error: Intente de nuevo.");
        }
    }
}
