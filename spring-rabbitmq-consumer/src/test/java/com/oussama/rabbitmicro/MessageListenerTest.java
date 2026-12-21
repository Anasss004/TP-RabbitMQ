package com.oussama.rabbitmicro;

import org.junit.jupiter.api.Test;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.core.MessageProperties;
import org.springframework.amqp.support.converter.MessageConverter;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.*;

class MessageListenerTest {
    @Test
    void convertsJsonToCustomMessage() {
        MessageConverter converter = new MQConfig().messageConverter();
        CustomMessage original = new CustomMessage("id-1", "Bonjour", new Date(1000));
        Message encoded = converter.toMessage(original, new MessageProperties());
        assertEquals("application/json", encoded.getMessageProperties().getContentType());
        CustomMessage decoded = (CustomMessage) converter.fromMessage(encoded);
        assertEquals("Bonjour", decoded.getMessage());
        assertEquals(original.getMessageDate(), decoded.getMessageDate());
    }
}
