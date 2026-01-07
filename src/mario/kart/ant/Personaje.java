package mario.kart.ant;

public abstract class Personaje {

    protected String nombre;
    protected int aceleracion;
    protected int velocidad;
    protected int peso;

    public Personaje(String nombre, int aceleracion, int velocidad, int peso) {
        this.nombre = nombre;
        this.aceleracion = aceleracion;
        this.velocidad = velocidad;
        this.peso = peso;
    }

    // Método concreto
    public void mostrarEstadisticas() {
        System.out.println("Personaje: " + nombre);
        System.out.println("Aceleración: " + aceleracion);
        System.out.println("Velocidad: " + velocidad);
        System.out.println("Peso: " + peso);
    }

    // Métodos abstractos (obligan a las subclases a implementarlos)
    public abstract void usarHabilidadEspecial();

    public abstract int calcularVelocidadFinal();
}
