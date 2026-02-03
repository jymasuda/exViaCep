import br.com.viacep.conversor.ParaJSON;
import br.com.viacep.modelos.Endereco;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner scan = new Scanner(System.in);
        Gson gson = new GsonBuilder()
                .setFieldNamingPolicy(FieldNamingPolicy.UPPER_CAMEL_CASE)
                .setPrettyPrinting()
                .create();


        String busca = "";
        int selecao = 0;

            System.out.println("Insira a opção desejada: \n" +
                                "1. Buscar endereço por CEP\n" +
                                "-1. Sair");
            selecao = Integer.parseInt(scan.nextLine());
            switch(selecao) {
                case 1:
                    System.out.println("Insira um CEP para consulta: ");
                    busca = scan.nextLine();
                    Endereco endereco = new Endereco(busca);
                    try {
                        endereco = endereco.buscarPorCep(busca);
                    }catch (RuntimeException e){
                        System.out.println(e.getMessage());
                        System.out.println("Finalizando Aplicação");
                    }
                    ParaJSON conversor = new ParaJSON();
                    conversor.EscreverEnderecoJSON(endereco);
                    System.out.println(endereco.toString());
                    break;
                case -1:
                    break;
            }


    }

}
