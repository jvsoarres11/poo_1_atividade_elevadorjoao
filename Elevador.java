public class Elevador {
    private int AndarAtual;
    private int TotalAndares;
    private int CapacidaDePessoas;
    private int PessoasElevador;

    private boolean portaAberto;
    public void abrirPorta(){
    System.out.println("--Método abrir");
    portaAberto=true;
    System.out.println("Porta aberta com sucesso!");

    }

    public void fecharPorta(){
        System.out.println("--Método fechar");
        portaAberto=false;
        System.out.println("Porta fechada com sucesso!");
    }


    public Elevador(int totalAndares, int capacidade) {
        this.AndarAtual = 0;
        this.TotalAndares = totalAndares;
        this.CapacidaDePessoas = capacidade;
        this.PessoasElevador = 0;
    }

    public void entra() {
        System.out.println("-- Método entra");
        if (PessoasElevador < CapacidaDePessoas) {
            PessoasElevador++;
            System.out.println("1 pessoa entrou. Total: " + PessoasElevador);
        } else {
            System.out.println("Elevador está cheio!");
        }
    }

    public void sair() {
        System.out.println("-- Método sair");
        if (PessoasElevador > 0) {
            PessoasElevador--;
            System.out.println("1 pessoa saiu. Total: " + PessoasElevador);
        } else {
            System.out.println("Elevador está vazio!");
        }
    }

    public void subir() {
        System.out.println("-- Método subir");
        if (portaAberto) {
            System.out.println("A Porta está aberta!");
            return;
        }
        System.out.println("Andar atual: " + AndarAtual);
        System.out.println("Total de andares: " + TotalAndares);
        if (AndarAtual < TotalAndares) {
            AndarAtual++;
            System.out.println("Subindo para o próximo andar: " + AndarAtual);
        } else {
            System.out.println("O elevador está no último andar!");

            }

    }

    public void descer() {
        System.out.println("-- Método descer");
        if (portaAberto) {
            System.out.println("A Porta está aberta!");
            return;}
        if (AndarAtual > 0) {
            AndarAtual--;
            System.out.println("Descendo para o próximo andar: " + AndarAtual);
        } else {
            System.out.println("O elevador está no térreo!");

            }

    }

    public int getAndarAtual() { return AndarAtual; }
    public int getPessoasElevador() { return PessoasElevador; }
}
