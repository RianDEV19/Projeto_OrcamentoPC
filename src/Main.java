public class Main {
    public static void main(String[] args){
        Peca proc = new Peca("AMD Ryzen 9 5950x", 2500, TipoPeca.PROCESSADOR);
        Peca placa = new Peca("Asus TUF Gaming B550M", 1200,TipoPeca.PLACA_MAE);
        Peca video = new Peca("Rx9070xt", 2500, TipoPeca.PLACA_DE_VIDEO);
        Peca armazenamento = new Peca("SSD Nvme Kingstom 2TB", 2000, TipoPeca.ARMAZENAMENTO);
        Peca gabinete = new Peca("Gabinete DarkFlash" ,300, TipoPeca.GABINETE);
        Peca fonte = new Peca("Fonte MSI 850W 80plus", 350,TipoPeca.FONTE);
        Peca ram = new Peca("Ram asgard 32gb 3200mhz", 1000, TipoPeca.MEMORIA_RAM);

        Computador pcGamer = new Computador(proc,placa,video,armazenamento,gabinete,fonte,ram);

        Orcamento orcamento = new Orcamento("Joao da Silva", pcGamer,250);

        orcamento.gerarRelatorio();


    }


}
