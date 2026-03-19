
public class Pedido {

    public double calcularValorFinal(double valorTotal, int tipoCliente, boolean clienteAtivo, int pontosAcumulados) {
        double valorFinal;
        if (clienteAtivo) {
            if (tipoCliente == 1) {
                valorFinal = valorTotal * 0.9;
            } else if (tipoCliente == 2) {
                valorFinal = valorTotal * 0.85;
            } else if (tipoCliente == 3) {
                valorFinal = (pontosAcumulados > 100) ? valorTotal * 0.75 : valorTotal * 0.8;
            } else {
                valorFinal = valorTotal;
            }

            if (valorTotal > 1000) {
                valorFinal -= (pontosAcumulados > 200) ? 100 : 50;
            }
        } else {
            valorFinal = valorTotal;
        }

        if (valorTotal > 1000) {
            if (pontosAcumulados > 200) {
                valorFinal = valorFinal - 100;
            } else {
                valorFinal = valorFinal - 50;
            }
        } else {
            valorFinal = valorTotal;
        }
        return valorFinal;
    }
}


