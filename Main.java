public class Main {
    public static void main(String[] args) {
        Elevador elevador = new Elevador(5, 3);



        elevador.abrirPorta();
        elevador.entra();
        elevador.entra();
        elevador.entra();
        elevador.entra();
        elevador.subir();
        elevador.fecharPorta();
        elevador.subir();
        elevador.fecharPorta();
        elevador.subir();
        elevador.subir();
        elevador.subir();
        elevador.subir();
        elevador.fecharPorta();
        elevador.abrirPorta();
        elevador.sair();
        elevador.sair();
        elevador.sair();
        elevador.sair();
        elevador.fecharPorta();
        elevador.descer();
        elevador.descer();
        elevador.descer();
        elevador.descer();
        elevador.descer();
        elevador.descer();


        System.out.println("Andar atual: " + elevador.getAndarAtual());
    }
}
