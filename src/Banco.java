import java.util.ArrayList;

public class Banco {
    ArrayList<Conta> conta = new ArrayList<>();
    public void adicionarConta(Conta nome){
        conta.add(nome);
    }
    public void buscarConta(String titular){

        for(Conta s : conta){
            if(titular.equalsIgnoreCase(s.getTitular())){
                System.out.println("Conta: "+s.getTitular()+" | Saldo: "+s.getSaldo());
            }else{
                System.out.println("Erro: Conta não encontrada.");
            }
        }
    }
    //lista de contas
    public void listaDeContas(){
        for(Conta c : conta){
            System.out.println("Conta: "+c.getTitular()+" | Saldo: "+c.getSaldo());
        }
    }
    public void tranfer(String de , String para , double valor){
        Conta origem = getConta(de);
        Conta destino = getConta(para);
        for(Conta t : conta){
            if(de.equalsIgnoreCase(t.getTitular())) origem = t;
            if (para.equalsIgnoreCase(t.getTitular())) destino = t;
        }
        //Verificar se as contas existente
        if(origem == null || destino == null) {
            System.out.println("Erro: Umas das contas não foi encontrada");
            return;
        }
        //Transferencia
        origem.transferir(destino, valor);
    }
    public Conta getConta(String titular){
        for(Conta s : conta ){
            if(titular.equalsIgnoreCase(s.getTitular())) {
                return s;
            }
        }
        return null;
    }

}

