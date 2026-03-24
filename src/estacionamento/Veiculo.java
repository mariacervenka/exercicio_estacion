package estacionamento;

public class Veiculo {

    String placa ;
    String modelo;
    String marca;
    Proprietario proprietario;


    public Veiculo(Proprietario proprietario, String marca, String modelo, String placa) {

        this.proprietario = proprietario;
        this.marca = marca;
        this.modelo = modelo;
        this.placa = placa;

    }

}//objeto veiculo
