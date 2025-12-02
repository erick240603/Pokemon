public class Pokemon implements Capturable {

    private String nombre;
    private String tipoPrincipal;
    private String tipoSecundario;
    private int numeroPokedex;

    public Pokemon(String nombre, String tipoPrincipal, String tipoSecundario, int numeroPokedex) {
        this.nombre = nombre;
        this.tipoPrincipal = tipoPrincipal;
        this.tipoSecundario = tipoSecundario;
        this.numeroPokedex = numeroPokedex;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipoPrincipal() {
        return tipoPrincipal;
    }

    public String getTipoSecundario() {
        return tipoSecundario;
    }

    public int getNumeroPokedex() {
        return numeroPokedex;
    }
    @Override
    public String obtenerInformacion() {
        return "Pokémon #" + numeroPokedex + ": " + nombre +
                " | Tipo: " + tipoPrincipal +
                (tipoSecundario != null ? "/" + tipoSecundario : "");
    }
}

