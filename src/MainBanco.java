void main() {
    Scanner scanner = new Scanner(System.in);
    Banco banco = new Banco();

    int opcao;
    System.out.println("=====================");
    System.out.println(" Simulacao Bancaria: ");
    System.out.println("=====================");
    do {
        System.out.println("[1] Cadastrar conta:");
        System.out.println("[2] Ver saldo");
        System.out.println("[3] Depositar");
        System.out.println("[4] Sacar");
        System.out.println("[5] Transferir");
        System.out.println("[6] Lista de contas");
        System.out.println("[7] Sair");

        System.out.print("=== Opção:");
        opcao = scanner.nextInt();

        switch (opcao){
            case 1:
                scanner.nextLine();
                System.out.print("Digite seu nome: ");
                String titular = scanner.nextLine();
                Conta conta = new Conta();
                conta.criarConta(titular);
                banco.adicionarConta(conta);
                break;
            case 2:
                scanner.nextLine();
                System.out.print("Conta: ");
                String nome = scanner.nextLine();
                banco.buscarConta(nome);
                break;
            case 3:
                scanner.nextLine();
                System.out.println("Conta: ");
                String deptitular = scanner.nextLine();
                System.out.println("Valor: ");
                double valor = scanner.nextDouble();
                Conta Deposito = banco.getConta(deptitular);
                if(Deposito != null){
                    Deposito.depositar(valor);
                    System.out.println("Deposito efetuado com sucesso.");
                }
                break;
            case 4:
                scanner.nextLine();
                System.out.println("Conta: ");
                String sacConta = scanner.nextLine();
                System.out.println("Valor: ");
                double sacValor = scanner.nextDouble();
                Conta sac = banco.getConta(sacConta);
                if(sac != null){
                    sac.sacar(sacValor);
                }
                break;
            case 5:
                scanner.nextLine();
                System.out.println("De: ");
                String origem = scanner.nextLine();
                System.out.println("Para: ");
                String destino = scanner.nextLine();
                System.out.println("Valor: ");
                double tValor = scanner.nextDouble();
                banco.transfer(origem, destino, tValor);
                break;
            case 6:
                banco.listaDeContas();
                break;
            case 7:
                System.out.println("Saindo..");
                break;
        }
    }while (opcao != 7);

}