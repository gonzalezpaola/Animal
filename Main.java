public class Main {
    public static void main(String[] args) {

        Animal animal1 = new Animal("Animal Genérico", 5);
        animal1.hacerSonido();

        System.out.println();

        Animal animal2 = new Perro("Max", 3, "Labrador");
        animal2.hacerSonido(); // Se ejecuta el método sobrescrito
    }
}