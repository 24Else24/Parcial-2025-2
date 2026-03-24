import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import java.util.Scanner;

public class combates {
    static Scanner sc = new Scanner(System.in);
    static Random random = new Random();

    class Equipo {
        String nombre;
        datos pokemon1;
        datos pokemon2;
        datos pokemon3;
        datos pokemon4;
        double vida = 100;
        double efectividad;

        //*contadoress*

        // Enfrentamientos completos (4 pokemones vs 4 pokemones)
        int partidasJugadas = 0;
        int ganadas = 0;
        int perdidas = 0;

        // Combates individuales (pokemon vs pokemon)
        int enfrentamientosJugados = 0;
        int enfrentamientosGanados = 0;
        int enfrentamientosPerdidos = 0;

        Equipo(String nombre, datos poke1, datos poke2, datos poke3, datos poke4) {
            this.nombre = nombre;
            this.pokemon1 = poke1;
            this.pokemon2 = poke2;
            this.pokemon3 = poke3;
            this.pokemon4 = poke4;
        }

        double getPorcentajeVictorias() {
            if (enfrentamientosJugados == 0)
                return 0;
            return (enfrentamientosGanados * 100.0) / enfrentamientosJugados;
        }

        // Resetear el equipo
        void reiniciar() {
            this.vida = 100;
            this.efectividad = 1.0;
        }
    }

    public Equipo[] crearTorneo(datos[] allPokemones) {
        Equipo[] equipos = new Equipo[4]; //declaro 4 equipos
        boolean[] usados = new boolean[allPokemones.length];

        System.out.println("\n=== SELECCIONA TU EQUIPO (4 POKEMONES) ===");
        datos poke1 = null, poke2 = null, poke3 = null, poke4 = null;

        for (int i = 0; i < 4; i++) { //seleccion de 4 pokemones para el jugador
            boolean pokemonValido = false;
            while (!pokemonValido) {
                try {
                    System.out.println("\nPokemones disponibles:");
                    mostrarPokemonesdisponibles(allPokemones, usados);
                    System.out.print("Selecciona el ID del pokemon " + (i + 1) + ": ");
                    String entrada = sc.nextLine();
                    int id = Integer.parseInt(entrada);

                    boolean encontrado = false;
                    for (int j = 0; j < allPokemones.length; j++) {
                        if (allPokemones[j] != null && allPokemones[j].getId() == id && !usados[j]) {
                            if (i == 0)
                                poke1 = allPokemones[j];
                            else if (i == 1)
                                poke2 = allPokemones[j];
                            else if (i == 2)
                                poke3 = allPokemones[j];
                            else if (i == 3)
                                poke4 = allPokemones[j];

                            usados[j] = true;
                            pokemonValido = true;
                            encontrado = true;
                            break;
                        }
                    }
                    if (!encontrado) {
                        System.out.println("Error: Pokemon no encontrado o ya seleccionado. Intente de nuevo.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Error: Debe ingresar un número válido. Intente de nuevo.");
                } catch (Exception e) {
                    System.out.println("Error: Entrada inválida. Intente de nuevo.");
                }
            }
        }
        equipos[0] = new Equipo("Jugador", poke1, poke2, poke3, poke4); //asigna los pokemones al jugador

        // Equipos aleatorios
        ArrayList<datos> disponibles = new ArrayList<>();
        for (int i = 0; i < allPokemones.length; i++) {
            if (allPokemones[i] != null && !usados[i]) {
                disponibles.add(allPokemones[i]);
            }
        }
        Collections.shuffle(disponibles);

        //pone nombre a todos los rivales
        equipos[1] = new Equipo("Enemigo 1",
                disponibles.get(0),
                disponibles.get(1),
                disponibles.get(2),
                disponibles.get(3));

        equipos[2] = new Equipo("Enemigo 2",
                disponibles.get(4),
                disponibles.get(5),
                disponibles.get(6),
                disponibles.get(7));

        equipos[3] = new Equipo("Enemigo 3",
                disponibles.get(8),
                disponibles.get(9),
                disponibles.get(10),
                disponibles.get(11));

        return equipos;

    }

    private void mostrarPokemonesdisponibles(datos[] allPokemones, boolean[] usados) {
        for (int i = 0; i < allPokemones.length; i++) {
            if (allPokemones[i] != null && !usados[i]) {
                System.out.printf("ID: %d - %s (Ataque: %d, Defensa: %d)\n",
                        allPokemones[i].getId(),
                        allPokemones[i].getNombre(),
                        allPokemones[i].getAtaque(),
                        allPokemones[i].getDefensa());
            }
        }
    }

    private double getEfectividad(int tipoAtacante, int tipoDefensor) {
        if (tipoAtacante == 1) {
            if (tipoDefensor == 2)
                return 2.0;
            if (tipoDefensor == 3)
                return 0.5;
        } else if (tipoAtacante == 2) {
            if (tipoDefensor == 3)
                return 2.0;
            if (tipoDefensor == 1)
                return 0.5;
        } else if (tipoAtacante == 3) {
            if (tipoDefensor == 1)
                return 2.0;
            if (tipoDefensor == 2)
                return 0.5;
        } else if (tipoAtacante == 4) {
            if (tipoDefensor == 1)
                return 2.0;
        }
        return 1.0;
    }

    public void jugar(datos[] allPokemones) {
        Equipo[] equipos = crearTorneo(allPokemones);

        System.out.println("\n=== INICIO DEL TORNEO ===\n");
        System.out.println("Semifinal 1: " + equipos[0].nombre + " vs " + equipos[1].nombre);
        int ganadorSemifinal1 = disputarEnfrentamiento(equipos[0], equipos[1]);

        System.out.println("\nSemifinal 2: " + equipos[2].nombre + " vs " + equipos[3].nombre);
        int ganadorSemifinal2 = disputarEnfrentamiento(equipos[2], equipos[3]);

        Equipo finalista1 = (ganadorSemifinal1 == 0) ? equipos[0] : equipos[1];
        Equipo finalista2 = (ganadorSemifinal2 == 0) ? equipos[2] : equipos[3];

        System.out.println("\n=== FINAL: " + finalista1.nombre + " vs " + finalista2.nombre + " ===");
        int ganadorFinal = disputarEnfrentamiento(finalista1, finalista2);
        Equipo campeon = (ganadorFinal == 0) ? finalista1 : finalista2;

        System.out.println("\n🏆 CAMPEÓN: " + campeon.nombre + " 🏆\n");

        mostrarTablaposiciones(equipos);
    }

    private int disputarEnfrentamiento(Equipo equipoA, Equipo equipoB) {
        // Reiniciar equipos
        equipoA.reiniciar();
        equipoB.reiniciar();

        System.out.println("\n=================================================");
        System.out.println("ENFRENTAMIENTO: " + equipoA.nombre + " vs " + equipoB.nombre);
        System.out.println("=================================================\n");

        // Efectividades iniciales
        equipoA.efectividad = getEfectividad(equipoA.pokemon1.getTipo(), equipoB.pokemon1.getTipo());
        equipoB.efectividad = getEfectividad(equipoB.pokemon1.getTipo(), equipoA.pokemon1.getTipo());

        int turno = 1;
        boolean combateActivo = true;

        while (combateActivo) {
            // ----------------------
            // TURNO DE A (IMPAR)
            // ----------------------
            if (turno % 2 == 1) {
                double daño = 50 * (equipoA.pokemon1.getAtaque() / (double) equipoA.pokemon1.getDefensa())
                        * equipoA.efectividad;
                System.out.println("=================================================");
                System.out.println("Turno: " + turno +
                        "\nVida de " + equipoA.pokemon1.getNombre() + ": " + Math.round(equipoA.vida) +
                        "\nVida de " + equipoB.pokemon1.getNombre() + ": " + Math.round(equipoB.vida));
                System.out.println(equipoA.pokemon1.getNombre() + " ataca haciendo " + (int) daño + " de daño");
                equipoB.vida -= daño;

                // ¿Murió el Pokémon de B?
                if (equipoB.vida <= 0) {
                    System.out.println("El Pokémon " + equipoB.pokemon1.getNombre() + " de " + equipoB.nombre
                            + " se debilitó.");

                    // Incrementar estadísticas de combate individual
                    equipoA.enfrentamientosJugados++;
                    equipoB.enfrentamientosJugados++;
                    equipoA.enfrentamientosGanados++;
                    equipoB.enfrentamientosPerdidos++;

                    // Mover pokémon hacia adelante
                    equipoB.pokemon1 = equipoB.pokemon2;
                    equipoB.pokemon2 = equipoB.pokemon3;
                    equipoB.pokemon3 = equipoB.pokemon4;
                    equipoB.pokemon4 = null;

                    // ¿Ya no tiene más?
                    if (equipoB.pokemon1 == null) {
                        System.out.println(">>> " + equipoB.nombre + " pierde el enfrentamiento.");
                        equipoA.partidasJugadas++;
                        equipoB.partidasJugadas++;
                        equipoA.ganadas++;
                        equipoB.perdidas++;
                        combateActivo = false;
                        return 0; // A gana
                    }

                    // Si tiene más pokémon
                    equipoB.vida = 100;
                    System.out.println("Nuevo Pokémon de " + equipoB.nombre + ": " + equipoB.pokemon1.getNombre());
                    equipoB.efectividad = getEfectividad(equipoB.pokemon1.getTipo(), equipoA.pokemon1.getTipo());
                }
            }
            // ----------------------
            // TURNO DE B (PAR)
            // ----------------------
            else {
                double daño = 50 * (equipoB.pokemon1.getAtaque() / (double) equipoB.pokemon1.getDefensa())
                        * equipoB.efectividad;
                System.out.println("=================================================");
                System.out.println("Turno: " + turno +
                        "\nVida de " + equipoA.pokemon1.getNombre() + ": " + Math.round(equipoA.vida) +
                        "\nVida de " + equipoB.pokemon1.getNombre() + ": " + Math.round(equipoB.vida));
                System.out.println(equipoB.pokemon1.getNombre() + " ataca haciendo " + (int) daño + " de daño");
                equipoA.vida -= daño;

                if (equipoA.vida <= 0) {
                    System.out.println("El Pokémon " + equipoA.pokemon1.getNombre() + " de " + equipoA.nombre
                            + " se debilitó.");

                    // Incrementar estadísticas de combate individual
                    equipoA.enfrentamientosJugados++;
                    equipoB.enfrentamientosJugados++;
                    equipoB.enfrentamientosGanados++;
                    equipoA.enfrentamientosPerdidos++;

                    equipoA.pokemon1 = equipoA.pokemon2;
                    equipoA.pokemon2 = equipoA.pokemon3;
                    equipoA.pokemon3 = equipoA.pokemon4;
                    equipoA.pokemon4 = null;

                    if (equipoA.pokemon1 == null) {
                        System.out.println(">>> " + equipoA.nombre + " pierde el enfrentamiento.");
                        equipoA.partidasJugadas++;
                        equipoB.partidasJugadas++;
                        equipoB.ganadas++;
                        equipoA.perdidas++;
                        combateActivo = false;
                        return 1; // B gana
                    }

                    equipoA.vida = 100;
                    System.out.println("Nuevo Pokémon de " + equipoA.nombre + ": " + equipoA.pokemon1.getNombre());
                    equipoA.efectividad = getEfectividad(equipoA.pokemon1.getTipo(), equipoB.pokemon1.getTipo());
                }
            }

            turno++;

            // Pausa entre turnos
            try {
                System.out.println("Presiona Enter para continuar...");
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("Error: Intente de nuevo.");
            }
        }

        return -1; // No debería llegar aquí
    }

    public void mostrarTablaposiciones(Equipo[] equipos) {
        System.out.println("\n========== TABLA DE POSICIONES ==========");
        System.out.printf("%-12s %-4s %-4s %-4s   %-4s %-4s %-4s   %-8s\n",
                "Equipo", "PJ", "PG", "PP", "EJ", "EG", "EP", "% Victorias");
        System.out.println("---------------------------------------------------------------");

        Equipo[] equiposOrdenados = equipos.clone();
        for (int i = 0; i < equiposOrdenados.length - 1; i++) {
            for (int j = i + 1; j < equiposOrdenados.length; j++) {
                if (equiposOrdenados[j].ganadas > equiposOrdenados[i].ganadas) {
                    Equipo temp = equiposOrdenados[i];
                    equiposOrdenados[i] = equiposOrdenados[j];
                    equiposOrdenados[j] = temp;
                }
            }
        }

        for (Equipo equipo : equiposOrdenados) {
            System.out.printf("%-12s %-4d %-4d %-4d   %-4d %-4d %-4d   %-7.2f%%\n",
                    equipo.nombre,
                    equipo.partidasJugadas,
                    equipo.ganadas,
                    equipo.perdidas,
                    equipo.enfrentamientosJugados,
                    equipo.enfrentamientosGanados,
                    equipo.enfrentamientosPerdidos,
                    equipo.getPorcentajeVictorias());
        }
        System.out.println("=========================================");
    }
}
