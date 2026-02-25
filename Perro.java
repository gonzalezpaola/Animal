public class Perro extends Animal {

    protected String raza;

    public Perro(String nombre, int edad, String raza) {
        super(nombre, edad);
        this.raza = raza;  
    }

    @Override
    public void hacerSonido() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad + " años");
        System.out.println("Raza: " + raza);
        System.out.println("El perro dice: ¡Guau guau!");
    }
}