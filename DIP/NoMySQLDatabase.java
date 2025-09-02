package DIP;

public class NoMySQLDatabase implements BancoDeDados {
    public void salvar(Pedido pedido) { 
        System.out.println("Nao bd");
    }
}
