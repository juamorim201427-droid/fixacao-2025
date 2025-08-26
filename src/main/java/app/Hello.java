package app;

public class Hello {
    public static void main(String[] args) {
        //System.out.println("Olá mundo!");
        Genero g = new Genero(1, "Aventura");

        Genero g2 = new Genero(0, "");

        System.out.println(g.getNome());
        System.out.println(g2.getId());
    }
}


