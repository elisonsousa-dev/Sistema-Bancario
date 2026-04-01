public class Conta {
        private String titular;
        private double saldo;

        public String getTitular(){
            return titular;
        }
        public void setTitular(String titular){
            this.titular = titular;
        }
        public double getSaldo(){
            return saldo;
        }
        public void criarConta(String nome ){
            this.setTitular(nome);
            this.saldo = 0;
        }
        public void depositar(double valor){
            if(titular.equalsIgnoreCase(getTitular())){
                this.saldo += valor;
            }
        }
        public boolean sacar(double sacar){
            if(sacar > getSaldo()){
                System.out.println("Erro: Saldo insuficiente");
                return false;
            }else if(sacar < 0) {
                System.out.println("Erro: Valor invalido");
                return false;
            }else{
                this.saldo -= sacar;
                return true;
            }
        }

        public boolean transferir(Conta destino , double valor){
            if(valor < 0){

                System.out.println("Erro: Valor invalido.");

            }else if(valor > getSaldo()){

                System.out.println("Erro: Saldo insuficiente.");

            }else
            if(this.saldo >= valor){
                this.saldo -= valor;
                destino.saldo += valor;
                System.out.println("Transferencia efetuada com sucesso.");
                return false;
            }
            return true;

        }

    }

