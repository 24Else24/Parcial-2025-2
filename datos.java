public class datos {
    private int id;
    private String nombre;
    private int tipo;
    private int ataque;
    private int defensa;
    private boolean usado;
    private int vida = 100;

    public datos() {
    }

    public datos(int id, String nombre, int tipo, int ataque, int defensa) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.ataque = ataque;
        this.defensa = defensa;
    }

    // Gets

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getTipo() {
        return tipo;
    }

    public int getAtaque() {
        return ataque;
    }

    public int getDefensa() {
        return defensa;
    }

    public boolean getUsado() {
        return usado;
    }

    public int getVida() {
        return vida;
    }

    // Sets

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }

    public void setAtaque(int ataque) {
        this.ataque = ataque;
    }

    public void setDefensa(int defensa) {
        this.defensa = defensa;
    }

    public void setUsado(boolean usado) {
        this.usado = usado;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }
}
