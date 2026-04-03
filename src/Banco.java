import java.util.HashMap;

public class Banco {
   HashMap<String, Conta> contas = new HashMap<>();

    public void adicionarConta(Conta conta){
        contas.put(conta.getTitular(), conta);
    }
    public void buscarConta(String titular){
        Conta c = contas.get(titular);
        if(c != null){
            System.out.println("Conta: "+ c.getTitular()+" | Saldo: "+c.getSaldo());
        }else {
            System.out.println("Erro: Conta não encontrada");
        }
    }
    //lista de contas
    public void listaDeContas(){
        for(Conta c : contas.values()){
            System.out.println("Titular: "+c.getTitular()+" | Saldo: "+c.getSaldo());
        }
    }
    public void transfer(String de , String para , double valor){
        Conta origem = contas.get(de);
        Conta destino = contas.get(para);

        //Verificar se as contas existente
        if(origem == null || destino == null) {
            System.out.println("Erro: Umas das contas não foi encontrada");
            return;
        }
        //Transferencia
        origem.transferir(destino, valor);
    }
    public Conta getConta(String titular){
       return contas.get(titular);
    }

}

