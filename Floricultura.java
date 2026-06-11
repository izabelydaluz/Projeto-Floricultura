import java.util.Scanner;



class Cadastro{
    int id;
    String nome;
    int cpf;
    int telefone;
    String forma_pagamento;
    String endereco;

    public Cadastro(int id,String nome, int cpf, int telefone, String forma_pagamento, String endereco){
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.forma_pagamento = forma_pagamento;
        this.endereco = endereco;
    }
    
    public void mostrar(){
         System.out.println("id:" + id);
        System.out.println("nome:" + nome);
        System.out.println("cpf:" + cpf);
        System.out.println("telefone:" + telefone);
        System.out.println("forma de pagamento:" + forma_pagamento);
        System.out.println("endereço:" + endereco);

    }

}

class Boque_flores extends Cadastro{
    String tipo_flor;
    int quantidade;
    double preco;

    public Boque_flores(int id,String nome, int cpf, int telefone, String forma_pagamento, String endereco,String tipo_flor,int quantidade,double preco){

        super(id,nome, cpf, telefone, forma_pagamento, endereco);
        this.tipo_flor = tipo_flor;
        this.quantidade = quantidade;
        this.preco = preco;
    }
    
    public void mostrar(){
        super.mostrar();
        System.out.println("tipo da flor:"+ tipo_flor);
        System.out.println("quantidade:" + quantidade) ;
        System.out.println("preço:" + preco);
    }
}

class Vasos extends Cadastro{
    String tipo_vaso;
    String tamanho;
    int quantidade;
    double preco;

    public Vasos(int id,String nome, int cpf, int telefone, String forma_pagamento, String endereco,String tipo_vaso,String tamanho, int quantidade, double preco){

        super(id,nome, cpf, telefone, forma_pagamento, endereco);
        this.tipo_vaso = tipo_vaso;
        this.tamanho = tamanho;
        this.quantidade = quantidade;
        this.preco = preco;

    }

    public void mostrar(){
        super.mostrar();
        System.out.println("tipo do vaso:"+ tipo_vaso);
        System.out.println("tamanho:"+ tamanho);
        System.out.println("quantidade:" + quantidade) ;
        System.out.println("preço:" + preco);
    }
}

class Mudinhas extends Cadastro{
    String tipo_muda;
    int quantidade;
    double preco;


    public Mudinhas(int id,String nome, int cpf, int telefone, String forma_pagamento, String endereco,String tipo_muda, int quantidade, double preco){

        super(id,nome, cpf, telefone, forma_pagamento, endereco);
        this.tipo_muda = tipo_muda;
        this.quantidade = quantidade;
        this.preco = preco;
    }

    public void mostrar(){
        super.mostrar();
        System.out.println("tipo de muda:" + tipo_muda);
        System.out.println("quantidade:" + quantidade);
        System.out.println("preço:" + preco);
    }
}

public class Floricultura {
    public static void main(String[] args) {
        int id = 1;
        Scanner sc = new Scanner(System.in);
        Cadastro[] clientes = new Cadastro[100];
        Boque_flores[] boques = new Boque_flores[100];
        Vasos[] vasos = new Vasos[100];
        Mudinhas[] mudinhas = new Mudinhas[100];

        int qtdClientes = 0;
        int qtdBoques = 0;
        int qtdVasos = 0;
        int qtdMudinhas = 0;

      while (true) {

        System.out.println("-----------MENU INICIAL ----------\n1-Cadastrar\n2-pesquisar\n3-Alterar\n4-Excluir\n5-Sair");

        System.out.println("informe sua opção:");
        int opc = sc.nextInt();

        if(opc ==1){

            System.out.println("---------MENU SECUNDARIO--------\n-> informe o que deseja cadastrar\n1- cliente\n2-buque de flores\n3-vaso de planta\n4-mudinha\n5- voltar ao menu anterior");
            System.out.println("informe sua opção:");
            opc = sc.nextInt();

            if(opc == 1){
                System.out.println("informe o nome:");
                sc.nextLine();
                String nome = sc.nextLine();
                System.out.println("informe o cpf:");
                int cpf = sc.nextInt();
                System.out.println("informe o telefone:");
                int telefone = sc.nextInt();
                System.out.println("informe a forma de pagamento:");
                sc.nextLine();
                String forma_pagamento = sc.nextLine();
                System.out.println("informe o endereco:");
                String endereco = sc.nextLine();
                sc.nextLine();

                
                Cadastro cadastro = new Cadastro(id, nome,cpf, telefone, forma_pagamento,endereco);
                id++;
                clientes[qtdClientes] = cadastro;
                qtdClientes++;
                

                System.out.println("-----------CLIENTE CADASTRADO COM SUCESSO-----------");
                cadastro.mostrar();

            }else 
                
                if(opc ==2){

                System.out.println("informe o nome:");
                sc.nextLine();
                String nome = sc.nextLine();
                System.out.println("informe o cpf:");
                int cpf = sc.nextInt();
                System.out.println("informe o telefone:");
                int telefone = sc.nextInt();
                System.out.println("informe a forma de pagamento:");
                sc.nextLine();
                String forma_pagamento = sc.nextLine();
                System.out.println("informe o endereco:");
                sc.nextLine();
                String endereco = sc.nextLine();
                System.out.println("informe o tipo de flor:");
                sc.nextLine();
                String tipo_flor = sc.nextLine();
                System.out.println("informe a quantidade:");
                int quantidade = sc.nextInt();
                System.out.println("informe o preço:");
                double preco = sc.nextDouble();

                Boque_flores boque = new Boque_flores(id,nome,cpf, telefone, forma_pagamento,endereco, tipo_flor, quantidade, preco);
                id++;
                boques[qtdBoques] = boque;
                qtdBoques++;

                System.out.println("-----------BOQUE DE FLORES CADASTRADO COM SUCESSO-----------");
                boque.mostrar();

                
            }else 
                
                if(opc ==3){

                System.out.println("informe o nome:");
                sc.nextLine();
                String nome = sc.nextLine();
                System.out.println("informe o cpf:");
                int cpf = sc.nextInt();
                System.out.println("informe o telefone:");
                int telefone = sc.nextInt();
                System.out.println("informe a forma de pagamento:");
                sc.nextLine();
                String forma_pagamento = sc.nextLine();
                System.out.println("informe o endereco:");
                sc.nextLine();
                String endereco = sc.nextLine();
                System.out.println("informe o tipo de vaso:");
                sc.nextLine();
                String tipo_vaso = sc.nextLine();
                System.out.println("informe o tamanho:");
                sc.nextLine();
                String tamanho = sc.nextLine();
                System.out.println("informe a quantidade:");
                int quantidade = sc.nextInt();
                System.out.println("informe o preço:");
                double preco = sc.nextDouble();

                Vasos vaso = new Vasos(id,nome,cpf, telefone, forma_pagamento,endereco,tipo_vaso, tamanho, quantidade,  preco);
                id++;
                vasos[qtdVasos] = vaso;
                qtdVasos++;

                System.out.println("-----------VASO DE PLANTA CADASTRADO COM SUCESSO-------------");
                vaso.mostrar();
                
            }else 
                
                if(opc ==4){

                System.out.println("informe o nome:");
                sc.nextLine();
                String nome = sc.nextLine();
                System.out.println("informe o cpf:");
                int cpf = sc.nextInt();
                System.out.println("informe o telefone:");
                int telefone = sc.nextInt();
                System.out.println("informe a forma de pagamento:");
                sc.nextLine();
                String forma_pagamento = sc.nextLine();
                System.out.println("informe o endereco:");
                sc.nextLine();
                String endereco = sc.nextLine();
                System.out.println("informe o tipo de muda:");
                sc.nextLine();
                String tipo_muda = sc.nextLine();
                System.out.println("informe a quantidade:");
                int quantidade = sc.nextInt();
                System.out.println("informe o preço:");
                double preco = sc.nextDouble();

                Mudinhas muda = new Mudinhas(id,nome,cpf, telefone, forma_pagamento,endereco,tipo_muda, quantidade,  preco);
                id++;
                mudinhas[qtdMudinhas] = muda;
                qtdMudinhas++;

                System.out.println("-----------MUDINHA CADASTRADA COM SUCESSO-----------");
                muda.mostrar();
                
            }else 
                
                if(opc ==5){
                    continue;
                
            }



        }else 
        
            if(opc == 2){

                System.out.println("---------MENU DE PESQUISA--------\n->informe o que gostaria de pesquisar\n1-Cliente\n2-Boque de flores\n3-vaso de planta\n4-mudinha\n5-voltar ao menu inicial");

                System.out.println("informe sua opção:");
                opc = sc.nextInt();

                if (opc == 1) {

                    System.out.println("informe o ID:");
                    int buscaId = sc.nextInt();
                    boolean encontrado = false;

                    for(int i = 0; i < qtdClientes; i++){

                        if(clientes[i].id == buscaId){

                        clientes[i].mostrar();
                        encontrado = true;
                        break;
                        }

                         if(!encontrado){
                            System.out.println("Cliente não encontrado.");
                        }
                    }

               
                    
                } else 
                    if (opc == 2){
                    System.out.println("informe o Id:");
                    int buscaId = sc.nextInt();

                    boolean encontrado = false;
                    for(int i = 0; i < qtdBoques; i++){
                        if(boques[i].id == buscaId){
                            boques[i].mostrar();
                            encontrado = true;
                            break;
                        }
                        if (!encontrado){
                        System.out.println("boque não encontrado");
                    }
                    }
                    

                }else 
                    if (opc == 3){
                        System.out.println("informe o Id:");
                        int buscaId = sc.nextInt();
                        boolean encontrado = false;

                        for(int i = 0; i < qtdVasos ; i++){
                            if(vasos[i].id == buscaId){
                                vasos[i].mostrar();
                                encontrado = true;
                                break;
                            }

                            if (!encontrado){
                            System.out.println("vaso não encontrado");
                        }
                        }
                        

                }else 
                    
                    if (opc == 4){
                        System.out.println("informe o Id:");
                        int buscaId = sc.nextInt();
                        boolean encontrado = false;

                        for(int i = 0; i < qtdMudinhas ; i++){
                            if(mudinhas[i].id == buscaId){
                                mudinhas[i].mostrar();
                                encontrado = true;
                                break;
                            }

                            if (!encontrado){
                            System.out.println("mudinha não encontrada");
                        }
                        }
                        

                }else 
                    
                    if (opc == 5){
                        continue;
                }

        }else 
        
            if(opc == 3){
                System.out.println("---------MENU DE ALTERAÇÃO--------\n->informe o que gostaria de alterar\n1-Cliente\n2-Boque de flores\n3-vaso de planta\n4-mudinha\n5-voltar ao menu inicial");

                System.out.println("informe sua opção:");
                opc = sc.nextInt();

                if (opc == 1) {
                    System.out.println("Informe o ID:");
                    int buscaId = sc.nextInt();
                    boolean encontrado = false;

                    for(int i = 0; i < qtdClientes; i++){

                        if(clientes[i].id == buscaId){
                        sc.nextLine();

                        System.out.println("Novo nome:");
                        clientes[i].nome = sc.nextLine();

                        System.out.println("Novo telefone:");
                        clientes[i].telefone = sc.nextInt();

                        System.out.println("Alterado com sucesso!");

                        encontrado = true;
                        break;
                    }

                    
                }

                         
                } else 
                    if (opc == 2){
                    System.out.println("Informe o ID:");
                    int buscaId = sc.nextInt();
                    boolean encontrado = false;

                    for(int i = 0; i < qtdBoques; i++){

                        if(boques[i].id == buscaId){
                        sc.nextLine();

                        System.out.println("Novo nome:");
                        boques[i].nome = sc.nextLine();

                        System.out.println("Novo tipo de flor:");
                        boques[i].tipo_flor = sc.nextLine();

                        System.out.println("Alterado com sucesso!");

                        encontrado = true;
                        break;

                    }
                
                }
                    

                }else 
                    if (opc == 3){                    
                    System.out.println("Informe o ID:");
                    int buscaId = sc.nextInt();
                    boolean encontrado = false;

                    for(int i = 0; i < qtdVasos; i++){

                        if(vasos[i].id == buscaId){
                        sc.nextLine();

                        System.out.println("Novo nome:");
                        vasos[i].nome = sc.nextLine();

                        System.out.println("Novo tipo de vaso:");
                        vasos[i].tipo_vaso = sc.nextLine();

                        System.out.println("Alterado com sucesso!");

                        encontrado = true;
                        break;
                    }
                   
                }
                        

                }else 
                    
                    if (opc == 4){
                    System.out.println("Informe o ID:");
                    int buscaId = sc.nextInt();
                    boolean encontrado = false;

                    for(int i = 0; i < qtdMudinhas; i++){

                        if(mudinhas[i].id == buscaId){
                        sc.nextLine();

                        System.out.println("Novo nome:");
                        mudinhas[i].nome = sc.nextLine();

                        System.out.println("Novo tipo de mudinha:");
                        mudinhas[i].tipo_muda = sc.nextLine();

                        System.out.println("Alterada com sucesso!");

                        encontrado = true;
                        break;
                    }
                   
                }
                        

                }else 
                    
                    if (opc == 5){
                        continue;
                }

        }else 
        
            if(opc == 4){

                System.out.println("---------MENU DE REMOÇÃO--------\n->informe o que gostaria de remover\n1-Cliente\n2-Boque de flores\n3-vaso de planta\n4-mudinha\n5-voltar ao menu inicial");

                System.out.println("informe sua opção:");
                opc = sc.nextInt();

                if (opc == 1) {
                    
                  System.out.println("Informe o ID:");
                int buscaId = sc.nextInt();

                boolean encontrado = false;

                for(int i = 0; i < qtdClientes; i++){

                if(clientes[i].id == buscaId){

                for(int j = i; j < qtdClientes - 1; j++){
                    clientes[j] = clientes[j + 1];
                }

                qtdClientes--;
                clientes[qtdClientes] = null;

                System.out.println("Removido com sucesso!");
                

                encontrado = true;
                
                break;
                }
            }  
                

                         
                } else 
                    if (opc == 2){

                System.out.println("Informe o ID:");
                int buscaId = sc.nextInt();

                boolean encontrado = false;

                for(int i = 0; i < qtdBoques; i++){

                if(boques[i].id == buscaId){

                for(int j = i; j < qtdBoques - 1; j++){
                    boques[j] = boques[j + 1];
                }

                qtdBoques--;
                boques[qtdBoques] = null;

                System.out.println("Removido com sucesso!");

                encontrado = true;
                
                break;
                }
            } 
                    
                    

                }else 
                    if (opc == 3){   
                        System.out.println("Informe o ID:");
                        int buscaId = sc.nextInt();

                        boolean encontrado = false;

                        for(int i = 0; i < qtdVasos; i++){

                        if(vasos[i].id == buscaId){

                        for(int j = i; j < qtdVasos - 1; j++){
                            vasos[j] = vasos[j + 1];
                        }

                       qtdVasos--;
                        vasos[qtdVasos] = null;

                        System.out.println("Removido com sucesso!");

                        encontrado = true;
                      
                        break;
                        }
            }                  
                    

                }else 
                    if (opc == 4){

                        System.out.println("Informe o ID:");
                        int buscaId = sc.nextInt();

                        boolean encontrado = false;

                        for(int i = 0; i < qtdMudinhas; i++){

                        if(mudinhas[i].id == buscaId){

                        for(int j = i; j < qtdMudinhas - 1; j++){
                             mudinhas[j] = mudinhas[j + 1];
                        }

                        qtdMudinhas--;
                        mudinhas[qtdMudinhas] = null;

                        System.out.println("Removido com sucesso!");

                        encontrado = true;
                     
                        break;
                    }
                } 
                   
                }else 
                    
                    if (opc == 5){
                        continue;
                }


        }else 
            if(opc == 5){
                System.out.println("sistema encerando....");
                sc.close();
                break;

        }
        
    }

   }
    
}
    

