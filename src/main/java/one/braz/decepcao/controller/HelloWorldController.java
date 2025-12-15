package one.braz.decepcao.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/hello")
@Tag(name = "Hello World", description = "API de teste para retornar mensagem de saudação")
public class HelloWorldController {

  @Operation(
    summary = "Retorna uma mensagem de Hello World",
    description = "Endpoint simples que retorna uma mensagem de saudação 'Hello world!'"
  )
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Mensagem retornada com sucesso")
  })
  @GetMapping
  public String getHelloWorld() {
      return "Hello world!";
  }
}
