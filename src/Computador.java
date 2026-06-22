public class Computador {
    public Peca processador;
    public Peca placaMae;
    public Peca placaDeVideo;
    public Peca fonte;
    public Peca amazenamento;
    public Peca gabinete;
    public Peca memoriaRam;


    public Computador(Peca gabinete, Peca amazenamento, Peca fonte, Peca memoriaRam, Peca placaDeVideo, Peca placaMae, Peca processador) {
        this.gabinete = gabinete;
        this.amazenamento = amazenamento;
        this.fonte = fonte;
        this.memoriaRam = memoriaRam;
        this.placaDeVideo = placaDeVideo;
        this.placaMae = placaMae;
        this.processador = processador;
    }

    public double calcularValorDasPecas(){
        double soma = processador.price + placaMae.price + gabinete.price + amazenamento.price + fonte.price
                + memoriaRam.price + placaDeVideo.price;


        return soma;
    }
}
