package OCP;
public class Main {
    public static void main(String[] args) {
    
        Desconto DescontoVIP = new DescontoVIP();
        Desconto DescontoNormal = new DescontoNormal();
        
        double descontoVIP = DescontoVIP.calcular();
        double descontoNormal = DescontoNormal.calcular();

        System.out.println("Desconto VIP: R$ " + descontoVIP);
        System.out.println("Desconto Normal: R$ " + descontoNormal);
    }
}
