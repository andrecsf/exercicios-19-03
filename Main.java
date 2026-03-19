public class Main {
    public static void main(String[] args) {
        Pedido pedido = new Pedido();

        // Teste 1: Cliente ativo tipo 1
        double resultado1 = pedido.calcularValorFinal(500, 1, true, 50);
        System.out.println("Teste 1 - Resultado: " + resultado1);

        // Teste 2: Cliente ativo tipo 2
        double resultado2 = pedido.calcularValorFinal(800, 2, true, 150);
        System.out.println("Teste 2 - Resultado: " + resultado2);

        // Teste 3: Cliente ativo tipo 3 com muitos pontos
        double resultado3 = pedido.calcularValorFinal(1200, 3, true, 250);
        System.out.println("Teste 3 - Resultado: " + resultado3);

        // Teste 4: Cliente inativo
        double resultado4 = pedido.calcularValorFinal(1200, 1, false, 300);
        System.out.println("Teste 4 - Resultado: " + resultado4);

        // Teste 5: Cliente ativo tipo desconhecido
        double resultado5 = pedido.calcularValorFinal(1500, 5, true, 50);
        System.out.println("Teste 5 - Resultado: " + resultado5);
    }
}