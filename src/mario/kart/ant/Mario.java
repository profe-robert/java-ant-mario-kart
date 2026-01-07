package mario.kart.ant;

public class Mario extends Personaje {

    public Mario() {
        super("Mario", 7, 7, 6);
    }

    @Override
    public void usarHabilidadEspecial() {
        System.out.println("Mario usa Turbo Balanceado!");
    }

    @Override
    public int calcularVelocidadFinal() {
        return velocidad + (aceleracion - peso);
    }
}
