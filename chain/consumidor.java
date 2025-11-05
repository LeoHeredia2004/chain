public class consumidor {
    public static void main(String[] args) {
        absHandler cadeia = autorizacao.getCadeiaDeAutorizacao();

        System.out.println("Enviando requisição de R$ 500.00...");
        cadeia.handleRequest(500);

        System.out.println("\nEnviando requisição de R$ 10,000.00...");
        cadeia.handleRequest(10000);

        System.out.println("\nEnviando requisição de R$ 75,000.00...");
        cadeia.handleRequest(75000);
        
        System.out.println("\nEnviando requisição de R$ 1,000.00...");
        cadeia.handleRequest(1000);

    }
}
