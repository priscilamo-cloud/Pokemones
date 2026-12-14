public class Pokemon {

    // ATRIBUTOS (Estado del objeto) - Privados: Encapsulamiento
    private final String nombre;
    private final String tipo;
    private final int numeroPokedex;
    private int nivelPoder;

    // CONSTRUCTORES - Sobrecarga de constructores
    public Pokemon() {
        this.nombre        = "Charmander";
        this.tipo          = "Fuego";
        this.numeroPokedex = 4;
        this.nivelPoder    = 1;
    }

    public Pokemon(String nombre, String tipo, int numeroPokedex, int nivelPoder) {
        this.nombre        = nombre;
        this.tipo          = tipo;
        this.numeroPokedex = numeroPokedex;
        this.nivelPoder    = Math.max(1, Math.min(nivelPoder, 100));
    }

    // METODOS (Comportamiento del objeto)
    public String atacar() {
        int danoAtaque = nivelPoder * 2;
        return "[ATAQUE]" + nombre + " usa Ascuas de tipo " + tipo
                + " e inflige " + danoAtaque + " puntos de daño al rival!";
    }
    public String defender() {
        int resistencia = nivelPoder / 2;
        return "[DEFENSA]" + nombre + " se pone en guardia! Resistencia actual: " + resistencia + " puntos.";
    }
    public void subirDeNivel() {
        if (nivelPoder >= 100) {
            System.out.println("[NIVEL MAX]" + nombre + " ya se encuentra en su nivel máximo de poder (100)!");
        } else {
            int anterior = nivelPoder;
            nivelPoder = Math.min(nivelPoder + 10, 100);
            System.out.println("[NIVEL UP]" + nombre + " ha subido de nivel!"
                    + " Nivel de poder: " + anterior + " -> " + nivelPoder);
        }
    }

    public void recibirDano(int dano) {
        if (dano <= 0) {
            System.out.println("El daño debe ser un valor positivo.");
            return;
        }
        int anterior = nivelPoder;
        nivelPoder = Math.max(nivelPoder - dano, 1);
        System.out.println("[DAÑO]" + nombre + " recibió " + dano + " puntos de daño!"
                + " Nivel de poder: " + anterior + " -> " + nivelPoder);
        if (nivelPoder == 1) {
            System.out.println("[AVISO]" + nombre + " está muy debilitado!");
        }
    }

    // toString() - Sobrescritura con @Override
    @Override
    public String toString() {
        return "Hola Yo soy: Priscila Patricia Martin Ortega"
                + " y mi pokemon instanciado es: " + nombre
                + ", de tipo: " + tipo
                + ", con el identificador: " + String.format("%04d", numeroPokedex)
                + ", y puedo hacer estas cosas: atacar y defender.";
    }

}