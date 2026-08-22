public class corrente extends Conta {
    
    public double depositar() {

        return 10.000;
    }

    public double sacar() {
        return 5.000;

    }

    public void abrirConta() {
            this.setNumbank(numbank: 001);
            this.setNumero(numero: 10.114);


            System.out.println("Sua conta é: " + this.getNumbank());
    }

}
