public class Elevador {

    int andarAtual;
    int totalAndares;
    boolean portaAberta;

    public Elevador(int totalAndares) {
        this.totalAndares = totalAndares;
        andarAtual = 0;
        portaAberta = false;
    }

    public void abrirPorta() {
        portaAberta = true;
        System.out.println("Porta aberta");
    }

    public void fecharPorta() {
        portaAberta = false;
        System.out.println("Porta fechada");
    }

    public void subir() {
        if (portaAberta) {
            System.out.println("Feche a porta");
        } else if (andarAtual < totalAndares) {
            andarAtual++;
            System.out.println("Andar: " + andarAtual);
        }
    }

    public void descer() {
        if (portaAberta) {
            System.out.println("Feche a porta");
        } else if (andarAtual > 0) {
            andarAtual--;
            System.out.println("Andar: " + andarAtual);
        }
    }

    public void mostrarAndar() {
        System.out.println("Andar atual: " + andarAtual);
    }

    public void mostrarPorta() {
        System.out.println(portaAberta ? "Porta aberta" : "Porta fechada");
    }
}