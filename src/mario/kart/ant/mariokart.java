package mario.kart.ant;

public class mariokart {

    public static void main(String[] args) {

        Personaje mario = new Mario();
        Personaje luigi = new Luigi();
        Personaje bowser = new Bowser();

        mario.mostrarEstadisticas();
        mario.usarHabilidadEspecial();
        System.out.println("Velocidad final: " + mario.calcularVelocidadFinal());
        System.out.println();

        luigi.mostrarEstadisticas();
        luigi.usarHabilidadEspecial();
        System.out.println("Velocidad final: " + luigi.calcularVelocidadFinal());
        System.out.println();

        bowser.mostrarEstadisticas();
        bowser.usarHabilidadEspecial();
        System.out.println("Velocidad final: " + bowser.calcularVelocidadFinal());
    }
    
}
