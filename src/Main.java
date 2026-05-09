void main(){
    double limiteDiarioMaximo = 1000.0;

    Conta contaNaoAutenticada = new ContaProxy(false, limiteDiarioMaximo);

    contaNaoAutenticada.sacar(100.0);

    Conta contaAutenticada = new ContaProxy(true, limiteDiarioMaximo);

    contaAutenticada.sacar(500.0);

    contaAutenticada.sacar(300.0);

    contaAutenticada.sacar(300.0);

}