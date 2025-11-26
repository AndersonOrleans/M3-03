import java.util.Date;

public class MainApp {
    public static void main(String[] args) {

        Cor prata = new Cor(1, "Cor prata");

        Marca toyota = new Marca(1, "Toyota");

        Modelo corolla = new Modelo(1, "Corolla", toyota, ECategoria.GRANDE, 150, ETipoCombustivel.FLEX);

        PessoaFisica cliente1 = new PessoaFisica(1, "Anderson Orleans", "48 98428-0000", "email@email.com", new Date(), "079.017.778-48", new Date());

        Veiculo veiculo1 = new Veiculo(1, "ABC-1234", "Revisado", cliente1, corolla, prata);

        OrdemServico osCliente1 = new OrdemServico(1, new Date(), veiculo1);

        Servico lavagem = new Servico(1, "Lavagem Completa", 100.0, ECategoria.GRANDE);
        Servico cera = new Servico(2, "Cera", 50.0, ECategoria.GRANDE);

        ItemOS item1 = new ItemOS(lavagem.getValor(), "Lavagem feita", osCliente1, lavagem);
        ItemOS item2 = new ItemOS(cera.getValor(), "Cera passada", osCliente1, cera);

        osCliente1.add(item1);
        osCliente1.add(item2);

        osCliente1.setDesconto(10.0);

        print(osCliente1);

    }

    public static void print(OrdemServico os) {
        System.out.println(ImpressaoOS.impressaoOS(os));
    }



}