package agencia.service;

import agencia.model.Reserva;
import java.util.ArrayList;

public class SistemaAgencia {
    private ArrayList<Reserva> reservas = new ArrayList<>();

    public void adicionarReserva(Reserva reserva) { reservas.add(reserva); }
    public int getTotalReservas() { return reservas.size(); }

    public double getReceitaTotal() {
        double total = 0;
        for (Reserva r : reservas) total += r.calcularValorComDescontos();
        return total;
    }

    public void exibirDashboard() {
        System.out.println("\n===== DASHBOARD =====");
        System.out.println("Total de reservas: " + getTotalReservas());
        System.out.println("Receita total: R$ " + getReceitaTotal());
    }

    public void fazerBackup() {
        System.out.println("\nBackup realizado com sucesso! (simulação)");
    }
}
