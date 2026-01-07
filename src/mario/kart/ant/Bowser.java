package mario.kart.ant;

public class Bowser extends Personaje {

    public Bowser() {
        super("Bowser", 4, 9, 9);
    }

    @Override
    public void usarHabilidadEspecial() {
        System.out.println("Bowser usa Golpe Pesado!");
    }

    @Override
    public int calcularVelocidadFinal() {
        return velocidad - (peso / 2);
    }
}
