package oussama.microservices.messaging.service;

import oussama.microservices.messaging.domain.User;
import org.junit.jupiter.api.Test;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import static org.mockito.Mockito.*;

class ProducerServiceTest {
    @Test
    void sendsUserToDirectExchange() {
        RabbitTemplate rabbit = mock(RabbitTemplate.class);
        User user = new User("1", "Anas");
        new ProducerService(rabbit, "user.exchange", "user.routingkey").sendMessage(user);
        verify(rabbit).convertAndSend("user.exchange", "user.routingkey", user);
    }
}
