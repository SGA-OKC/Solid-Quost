package ISP;

public class Main {

    public static void main(String[] args) {

     
        Estagiario estagiario = new Estagiario();
        
        estagiario.baterPonto();
        estagiario.gerarRelatorio();
                
        System.out.println("Ponto batido e relatório gerado com sucesso!");
    }
}
