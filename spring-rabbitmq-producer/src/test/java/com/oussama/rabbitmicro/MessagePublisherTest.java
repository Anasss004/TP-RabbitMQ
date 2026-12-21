package com.oussama.rabbitmicro;

import org.junit.jupiter.api.Test;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MessagePublisherTest {
    @Test
    void publishesEnrichedMessage() {
        RabbitTemplate rabbit = mock(RabbitTemplate.class);
        CustomMessage msg = new CustomMessage(null, "Bonjour", null);
        assertEquals("Message Published", new MessagePublisher(rabbit).publishMessage(msg));
        assertNotNull(msg.getMessageId());
        assertNotNull(msg.getMessageDate());
        verify(rabbit).convertAndSend(MQConfig.EXCHANGE, MQConfig.ROUTING_KEY, msg);
    }
}
