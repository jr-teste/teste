package poo;

public class Carro {
//Propiedades | Atributos | campos | variaveis de instacia

    String cor;
    String placa;

    public Carro(String cor, String placa) {
        this.cor = cor;
        this.placa = placa;
    }
    public void detalhesCarro(){
        System.out.println("O carro tem a cor :" + cor + "e o munero da placa é :" + placa);
    }


//Metodo - comportamento do objeto, açoes
    public void acelerar() {
        System.out.println("O carro estar em movimento...");
    }
    public void freiar() {
        System.out.println("A velocidade do carro foi reduzida");
    }
    public void abastecer() {
        System.out.println("o carro estar sendo abastecido com gasolina");
    }



/* public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }
     */
}
