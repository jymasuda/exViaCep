package br.com.viacep.modelos;

import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Endereco {

    public Endereco(String cep) {
        this.cep = cep;
    }

    private String cep;
    private String logradouro;
    private String complemento;
    private String bairro;
    private String localidade;
    private String uf;

    public Endereco buscarPorCep(String cep){
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://viacep.com.br/ws/" + cep + "/json/"))
                .build();
        Endereco endereco = new Endereco(cep);

        HttpResponse<String> response = null;
        try {
            response = HttpClient
                    .newHttpClient()
                    .send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Não foi possível obter um endereço a partir desse CEP");
        }

        return new Gson().fromJson(response.body(), Endereco.class);
    }

    @Override
    public String toString() {
        return "cep: " + cep +
                ", logradouro: " + logradouro +
                ", complemento: " + complemento +
                ", bairro: " + bairro +
                ", localidade: " + localidade +
                ", uf: " + uf;

    }
}
