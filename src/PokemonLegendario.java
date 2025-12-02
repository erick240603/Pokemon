public class PokemonLegendario extends Pokemon {

    private String ubicacionEspecial;

    public PokemonLegendario(String nombre, String tipoPrincipal, String tipoSecundario, int numeroPokedex, String ubicacionEspecial) {
        super(nombre, tipoPrincipal, tipoSecundario, numeroPokedex);
        this.ubicacionEspecial = ubicacionEspecial;
    }

    public String getUbicacionEspecial() {
        return ubicacionEspecial;
    }

    @Override
    public String obtenerInformacion() {
        return super.obtenerInformacion() +
                " | Ubicación Especial: " + ubicacionEspecial;
    }
}
