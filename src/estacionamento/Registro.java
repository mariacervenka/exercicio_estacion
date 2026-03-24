package estacionamento;

public class Registro {

    Veiculo veiculo;
    String horaEntrada;
    String horaSaida;


    public Registro(String horaEntrada, Veiculo veiculo) {

        this.horaEntrada = horaEntrada;
        this.veiculo = veiculo;

    }//construtor reguistro

}//objeto registro
