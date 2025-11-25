package agencia.model;

public class PacoteViagem {
    private String destino;
    private double precoBase;
    private double desconto;

    public PacoteViagem(String destino, double precoBase) {
        this.destino = destino;
        this.precoBase = precoBase;
        this.desconto = 0;
    }

    public PacoteViagem(String destino, double precoBase, double desconto) {
        this.destino = destino;
        this.precoBase = precoBase;
        this.desconto = desconto;
    }

    public String getDestino() { return destino; }
    public double getPrecoBase() { return precoBase; }
    public double getDesconto() { return desconto; }
}
