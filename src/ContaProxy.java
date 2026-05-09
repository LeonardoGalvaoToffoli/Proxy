public class ContaProxy implements Conta {
    private ContaCorrente contaReal;
    private boolean usuarioAutenticado;
    private double limiteDiario;
    private double totalSacadoHoje;

    public ContaProxy(boolean usuarioAutenticado, double limiteDiario) {
        this.usuarioAutenticado = usuarioAutenticado;
        this.limiteDiario = limiteDiario;
        this.totalSacadoHoje = 0.0;
    }

    @Override
    public void sacar(double valor) {

        if (!usuarioAutenticado) {
            System.out.println("Usuário não autenticado. Saque bloqueado.\n");
            return;
        }

        if (totalSacadoHoje + valor > limiteDiario) {
            System.out.println("Limite diário excedido. Limite restante: R$ " + (limiteDiario - totalSacadoHoje) + "\n");
            return;
        }

        if (contaReal == null) {
            contaReal = new ContaCorrente();
        }

        contaReal.sacar(valor);

        totalSacadoHoje += valor;
        System.out.println("Operação concluída. Total sacado hoje: R$ " + totalSacadoHoje + "\n");
    }
}