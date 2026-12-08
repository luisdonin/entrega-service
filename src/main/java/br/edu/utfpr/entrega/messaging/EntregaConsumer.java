package br.edu.utfpr.entrega.messaging;

import br.edu.utfpr.entrega.config.RabbitConfig;
import br.edu.utfpr.entrega.domain.CompraEvento;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class EntregaConsumer {

    private static final Logger log = LoggerFactory.getLogger(EntregaConsumer.class);

    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;
    private final AtomicLong sequenciaEntrega = new AtomicLong(500);

    public EntregaConsumer(RabbitTemplate rabbitTemplate, ObjectMapper objectMapper) {
        this.rabbitTemplate = rabbitTemplate;
        this.objectMapper = objectMapper;
    }

    @RabbitListener(queues = RabbitConfig.FILA_ENTREGA)
    public void receber(String mensagem) {
        try {
            CompraEvento evento = objectMapper.readValue(mensagem, CompraEvento.class);
            String codigoRastreio = "ENT-" + sequenciaEntrega.incrementAndGet();
            log.info("Entrega {} liberada para a compra {}", codigoRastreio, evento.compraId());
            String emailEntrega = objectMapper.writeValueAsString(Map.of(
                    "tipo", "DADOS_ENTREGA",
                    "compraId", evento.compraId(),
                    "mensagem", "Pedido disponivel para entrega. Codigo: " + codigoRastreio));
            rabbitTemplate.convertAndSend(RabbitConfig.FILA_EMAIL, emailEntrega);
        } catch (Exception e) {
            log.error("Erro ao processar entrega", e);
            throw new IllegalStateException(e);
        }
    }
}
