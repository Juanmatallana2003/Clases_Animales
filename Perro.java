public class Perro extends Animal {

    public Perro(String nombre) {
        super("Perro");
    }

    @Override
    
    public void hacerSonido() {
        System.out.println("guauu guauu");
    }
}