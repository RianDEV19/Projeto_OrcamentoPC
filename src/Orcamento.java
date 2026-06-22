public class Orcamento {
    String nomeCliente;
    Computador pcMontado;
    double taxaDeMontagem;

    public Orcamento(String nomeCliente, Computador pcMontado, double taxaDeMontagem) {
        this.nomeCliente = nomeCliente;
        this.pcMontado = pcMontado;
        this.taxaDeMontagem = taxaDeMontagem;
    }

    public void gerarRelatorio(){

        double valorDasPecas = pcMontado.calcularValorDasPecas();

        double valorTotal = valorDasPecas + taxaDeMontagem;

        System.out.println("=========================================");
        System.out.println("          ORÇAMENTO DE MONTAGEM          ");
        System.out.println("=========================================");
        System.out.println("Cliente: " + nomeCliente);
        System.out.println("Processador: " + pcMontado.processador.name);
        System.out.println("Placa Mãe: " + pcMontado.placaMae.name);
        System.out.println("Placa de Vídeo: " + pcMontado.placaDeVideo.name);
        System.out.println("-----------------------------------------");
        System.out.println("Valor total das peças: R$ " + valorDasPecas);
        System.out.println("Taxa de serviço: R$ " + taxaDeMontagem);
        System.out.println("TOTAL A PAGAR: R$ " + valorTotal);
        System.out.println("=========================================");




    }
}
