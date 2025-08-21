package io.github.manoelcampos.vendas.api.feature.cidade;

import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.reactive.server.WebTestClient;

import static org.junit.jupiter.api.Assertions.*;

/**
* IT = Integration Test = Teste de Integração
* Teste de integração verificam o funcionamento da aplicação por completo.
* Neste caso, o teste vai de fato iniciar a aplicação
* para poder testar o controller.
*/

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class CidadeControllerIT {

    /*@Autowired injeta (criar automaticamente)
    * uma instância de um objeto
    * O client é um cliente HTTP
    * O WebTestClient é usado para fazer requisições HTTP.
    * Ele implementa uma API fluente, onde podemos encadear as chamadas os métodos.
    */

  @Autowired
  private WebTestClient client;

    @Test
    void findById() {
        findById(1);
    }

    private void findById(int id) {
        var cidadeEsperado = new Cidade(1);
        client.get()
              .uri("/cidade/{id}", id)
              .exchange()
              .expectStatus().isOk()
              .expectBody(Cidade.class)
              .isEqualTo(cidadeEsperado);
    }

    @Test
    void findByIdInexistente() {
        findByIdInexistente(9999);
    }

    private void findByIdInexistente(int idInexistente) {
        client.get()
                .uri("/cidade/{id}" , idInexistente)
                .exchange()
                .expectStatus().isNotFound();
    }

    @Test
    void deleteById() {
        int id = 10;
        client.delete()
                .uri("/cidade/{id}" , id)
                .exchange()
                .expectStatus().isNoContent();

        findByIdInexistente(9999);
    }

    @Test
    void deleteByIdNaoExclui() {
        int id = 1;
        client.delete()
                .uri("/cidade/{id}" , id)
                .exchange()
                .expectStatus().isEqualTo(409);

        findById(id);
    }
}
