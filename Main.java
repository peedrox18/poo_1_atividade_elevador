public class Main {
    public static void main(String[] args) {

        Elevador e = new Elevador(5);

        e.abrirPorta();
        e.fecharPorta();

        e.subir();
        e.subir();

        e.mostrarAndar();

        e.abrirPorta();
        e.subir();

        e.fecharPorta();
        e.descer();

        e.mostrarPorta();
    }
}