package br.com.viacep.conversor;

import br.com.viacep.modelos.Endereco;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.io.IOException;

public class ParaJSON {

   public void EscreverEnderecoJSON(Endereco endereco) throws IOException {
       Gson gson = new GsonBuilder().setPrettyPrinting().create();
       FileWriter fwriter = new FileWriter("endereco.json");
       fwriter.write(gson.toJson(endereco));
       fwriter.close();
   }

}
