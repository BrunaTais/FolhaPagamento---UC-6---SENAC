public class Horista extends Funcionario {

    private double horas;
    private double valorHora;

    public Horista(String nome, String cpf,
            String endereco, String telefone,
            String setor, double horas,
            double valorHora) {

        super(nome, cpf, endereco, telefone, setor);

        this.horas = horas;
        this.valorHora = valorHora;
    }

    @Override
    public double calcularPagamento() {

        return horas * valorHora;
    }

    @Override
    public void aplicarAumento(double porcentagem) {

        valorHora = valorHora
                + (valorHora * porcentagem / 100);
    }
}