import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class OrdemServico {

    private long numero;
    private Date agenda;
    private double desconto;  // Desconto percentual
    private double total;  // Total com o desconto aplicado

    private Veiculo veiculo;
    private EStatus eStatus;

    private List<ItemOS> itensOS = new ArrayList<>();

    // Construtor
    public OrdemServico(long numero, Date agenda, Veiculo veiculo) {
        this.numero = numero;
        this.agenda = agenda;
        this.veiculo = veiculo;
        this.eStatus = EStatus.ABERTA; // Ordem de serviço inicialmente aberta
    }

    // Método para adicionar item à ordem de serviço
    public void add(ItemOS item) {
        itensOS.add(item);
    }

    // Método para remover item da ordem de serviço
    public void remove(ItemOS item) {
        itensOS.remove(item);
    }

    // Método para calcular o total do serviço, aplicando o desconto percentual
    public double calcularServico() {
        total = 0;

        // Somar todos os itens
        for (ItemOS item : itensOS) {
            total += item.getValorServico();  // Adiciona o valor de cada serviço
        }

        // Calcular o desconto como percentual
        double descontoCalculado = total * (desconto / 100);  // Desconto percentual

        // Subtrair o desconto do total
        double totalComDesconto = total - descontoCalculado;

        // Garantir que o total não fique negativo
        if (totalComDesconto < 0) {
            totalComDesconto = 0;
        }

        return totalComDesconto;
    }

    // Getters e Setters
    public long getNumero() {
        return numero;
    }

    public void setNumero(long numero) {
        this.numero = numero;
    }

    public Date getAgenda() {
        return agenda;
    }

    public void setAgenda(Date agenda) {
        this.agenda = agenda;
    }

    public double getDesconto() {
        return desconto;
    }

    public void setDesconto(double desconto) {
        this.desconto = desconto;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public void setVeiculo(Veiculo veiculo) {
        this.veiculo = veiculo;
    }

    public List<ItemOS> getItensOS() {
        return itensOS;
    }

    public double getTotal() {
        return total;
    }

    public EStatus getStatus() {
        return eStatus;
    }

    public void setStatus(EStatus eStatus) {
        this.eStatus = eStatus;
    }

    @Override
    public String toString() {
        return "OrdemServico{" +
                "numero=" + numero +
                ", agenda=" + agenda +
                ", veiculo=" + veiculo.getPlaca() +
                '}';
    }
}
