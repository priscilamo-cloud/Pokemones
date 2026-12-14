//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("============================================");
        System.out.println("  Alumna: Priscila Patricia Martin Ortega");
        System.out.println("  Tarea 3: Clase Pokemon");
        System.out.println("============================================");
        System.out.println();



        // OBJETO 1: Constructor SIN parámetros (vacío)
        // Usa los valores por defecto definidos en el constructor vacío

        System.out.println("--- [ Constructor SIN parámetros ] ---");
        Pokemon charmander1 = new Pokemon(); // Nivel inicial = 1

        // toString() se invoca automáticamente con System.out.println
        System.out.println(charmander1);
        System.out.println();

        // Ejecutar los 4 métodos
        System.out.println(charmander1.atacar());
        System.out.println(charmander1.defender());
        charmander1.subirDeNivel();
        charmander1.recibirDano(3);
        System.out.println();


        // OBJETO 2: Constructor CON parámetros
        // Charmander en nivel de poder 50 (nivel intermedio)

        System.out.println("--- [ Constructor CON parámetros ] ---");
        Pokemon charmander2 = new Pokemon("Charmander", "Fuego", 4, 50);

        // Imprimir con toString()
        System.out.println(charmander2);
        System.out.println();

        // Ejecutar los 4 métodos
        System.out.println(charmander2.atacar());
        System.out.println(charmander2.defender());
        charmander2.subirDeNivel();
        charmander2.recibirDano(15);
        System.out.println();



        // OBJETO 3: Constructor CON parámetros
        // Charmander en nivel máximo 100

        System.out.println("--- [ Constructor CON parámetros - Nivel Máximo ] ---");
        Pokemon charmander3 = new Pokemon("Charmander", "Fuego", 4, 100);

        System.out.println(charmander3);
        System.out.println();

        System.out.println(charmander3.atacar());
        System.out.println(charmander3.defender());
        charmander3.subirDeNivel(); // Ya está en 100, muestra mensaje de nivel máximo
        charmander3.recibirDano(30);
        System.out.println();



        System.out.println("============================================");
        System.out.println(" Fin del programa");
        System.out.println("============================================");
    }
}