package agencia.model;

import agencia.interfaces.InterfaceReserva;

public class Reserva implements InterfaceReserva {
    private Cliente cliente;
    private PacoteViagem pacote;
    private int quantidadePessoas;

    public Reserva(Cliente cliente, PacoteViagem pacote) {
        this(cliente, pacote, 1);
    }

    public Reserva(Cliente cliente, PacoteViagem pacote, int quantidadePessoas) {
        this.cliente = cliente;
        this.pacote = pacote;
        this.quantidadePessoas = quantidadePessoas;
    }

    @Override
    public double calcularValorComDescontos() {
        double total = pacote.getPrecoBase() * quantidadePessoas;
        if (quantidadePessoas >= 4) total *= 0.90;
        return total;
    }

    @Override
    public void exibirResumo() {
        System.out.println("\n==== RESUMO DA RESERVA ====");
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("Destino: " + pacote.getDestino());
        System.out.println("Pessoas: " + quantidadePessoas);
        System.out.println("Valor total: R$ " + calcularValorComDescontos());
    }
}
