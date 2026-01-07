package mario.kart.ant;

public class Luigi extends Personaje {

    public Luigi() {
        super("Luigi", 8, 6, 5);
    }

    @Override
    public void usarHabilidadEspecial() {
        System.out.println("Luigi usa Salto Fantasma!");
    }

    @Override
    public int calcularVelocidadFinal() {
        return velocidad + aceleracion;
    }
}
