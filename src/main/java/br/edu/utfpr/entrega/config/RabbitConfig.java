package br.edu.utfpr.entrega.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String FILA_ENTREGA = "fila.entrega";
    public static final String FILA_EMAIL = "fila.email";

    @Bean
    public Queue filaEntrega() {
        return new Queue(FILA_ENTREGA, true);
    }

    @Bean
    public Queue filaEmail() {
        return new Queue(FILA_EMAIL, true);
    }
}
