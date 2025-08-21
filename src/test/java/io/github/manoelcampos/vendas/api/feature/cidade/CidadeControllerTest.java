package io.github.manoelcampos.vendas.api.feature.cidade;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

    // Slice Test: testa apenas um determinada camada da aplicação (não usa uma porta http).
    // Neste caso, um controller. Ele não inicia a aplicação,
    // ele faz o teste ser bem mais rápido e consumir menos memória.

@WebMvcTest(CidadeController.class)
class CidadeControllerTest {

    /*O MovkMvcTester é usado para simular
    * requisições http para os métodos do controller.
    * Mock pode traduzir como "simular".
    * Mock literalmente significa "zombar".
    * É zombar porque a classe MockMvcTester vai fingir que está
    * enviando requisições HTTP
    * Também tem API */

    @Autowired // Pede para o Spring instanciar o objeto
    private MockMvcTester client;

    /* @Autowired pede pro spring instanciar o objeto
     * Mas não dá pra usar aqui pois não
     * vai existir uma conexão com o banco,
     * não tem como o repositório funcionar
     * e não tem como o serviço funcionar
     * também, pois ele depende do repositório.
     */


    /**
     * Mock também significa "objeto fake" (falso).
     * Neste caso, estamos criando um service falso,
     * que finge que é um service real.
     * Ele é falso pois também vai fingir que o aceso ao banco, mas não
     * acessa pois no Slice Test não exite conexão com o banco.
     * É com uma pessoa que te dá uma cédula de dinheiro falsa.
     * Um objeto mock é como um "fantoche": você quem controla o funcionamento dele.
     * O dev é o ventríloquo que controla o fantoche.
     * Usamos o @MockitoBean para criar um mock(fantoche) do serviço.
     * Mockito é um das bibliotecas usadas pelo spring-test. https://site.mockito.org
     * @MockitoBean é a anoatação que substitui @MockBean
     */

    @MockitoBean
    private CidadeService service;

    @Test
    void findById() {
        final long id= 1;
        var cidadeEsperado = new Cidade(id);

        Mockito
                .when(service.findById(id))
                .thenReturn(Optional.of(cidadeEsperado));
        final var response =
                client.get()
                        .uri("/cidade/{id}", id) // URI é a mesma coisa que URl, ou seja, o endereço
                        .exchange()
                        .assertThat()
                        .hasStatusOk()
                        .bodyJson()
                        .convertTo(Cidade.class)
                        .isEqualTo(cidadeEsperado);


                /*.getResponse();
                assertEquals(HttpStatus.OK.value(), response.getStatus());
                */

                /*
                .expectBody(Cidade.class)
                .isEqualTo(cidadeEsperado);
                */
    }

    @Test
    void findByIdInvalido() {
        final long idInvalido = 0;
        var cidadeEsperado = new Cidade(idInvalido);

        final var response =
                client.get()
                        .uri("/cidade/{id}", idInvalido) // URI é a mesma coisa que URl, ou seja, o endereço
                        .exchange()
                        .assertThat()
                        .hasStatus(HttpStatus.BAD_REQUEST);


    }

    @Test
    void deleteById() {
        final long idInvalido = 0;

        client.delete()
                .uri("/cidade/{id}", idInvalido) // URI é a mesma coisa que URl, ou seja, o endereço
                .exchange()
                .assertThat()
                .hasStatus(HttpStatus.BAD_REQUEST);
    }

    @Test
    void delete() {
        final long id= 1;

        Mockito
                .when(service.deleteById(id))
                .thenReturn(true);

        final var response =
                client.delete()
                        .uri("/cidade/{id}", id) // URI é a mesma coisa que URl, ou seja, o endereço
                        .exchange()
                        .assertThat()
                        .hasStatus(HttpStatus.NO_CONTENT);
    }
}