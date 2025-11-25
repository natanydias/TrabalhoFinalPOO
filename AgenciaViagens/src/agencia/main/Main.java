package agencia.main;

import agencia.model.Cliente;
import agencia.model.PacoteViagem;
import agencia.model.Reserva;
import agencia.service.SistemaAgencia;

public class Main {
    public static void main(String[] args) {
        SistemaAgencia sistema = new SistemaAgencia();

        Cliente c1 = new Cliente("Ana", "12345678900", "ana@email.com");
        PacoteViagem p1 = new PacoteViagem("Rio de Janeiro", 1200.0);
        PacoteViagem p2 = new PacoteViagem("Salvador", 900.0, 5);

        Reserva r1 = new Reserva(c1, p1);
        Reserva r2 = new Reserva(c1, p2, 4);

        sistema.adicionarReserva(r1);
        sistema.adicionarReserva(r2);

        r1.exibirResumo();
        r2.exibirResumo();

        sistema.exibirDashboard();
        sistema.fazerBackup();
    }
}
