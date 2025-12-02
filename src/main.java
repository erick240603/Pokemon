import java.util.HashSet;
import java.util.Set;

public class main {
    public static void main(String[] args) {
        Set<Capturable> pokedex = new HashSet<>();

        pokedex.add(new Pokemon("Pikachu", "Eléctrico", null, 25));
        pokedex.add(new Pokemon("Charizard", "Fuego", "Volador", 6));

        pokedex.add(new PokemonLegendario("Mewtwo", "Psíquico", null, 150, "Cueva Celeste"));

        for (Capturable p : pokedex) {
            System.out.println(p.obtenerInformacion());
        }
    }
}

