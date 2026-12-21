package oussama.microservices.messagingconsumer.service;

import oussama.microservices.messagingconsumer.domain.User;
import oussama.microservices.messagingconsumer.repository.UserRepository;
import oussama.microservices.messagingconsumer.config.RabbitMQConfig;
import org.junit.jupiter.api.Test;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.core.MessageProperties;
import java.nio.charset.StandardCharsets;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ConsumerServiceTest {
    @Test
    void savesReceivedUser() {
        UserRepository repository = mock(UserRepository.class);
        User user = new User(null, "1", "Anas");
        when(repository.save(user)).thenReturn(new User(1L, "1", "Anas"));
        new ConsumerService(repository).receivedMessage(user);
        verify(repository).save(user);
    }

    @Test
    void deserializesProducerJsonIntoConsumerEntity() {
        MessageProperties properties = new MessageProperties();
        properties.setContentType("application/json");
        properties.setHeader("__TypeId__", "oussama.microservices.messaging.domain.User");
        // Le listener Spring AMQP fournit le type concret de son argument.
        properties.setInferredArgumentType(User.class);
        Message message = new Message("{\"userId\":\"1\",\"userName\":\"Anas\"}"
                .getBytes(StandardCharsets.UTF_8), properties);
        User user = (User) new RabbitMQConfig().jsonMessageConverter().fromMessage(message);
        assertNull(user.getId());
        assertEquals("1", user.getUserId());
        assertEquals("Anas", user.getUserName());
    }
}
