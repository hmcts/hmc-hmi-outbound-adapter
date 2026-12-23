package uk.gov.hmcts.reform.hmc;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.wiremock.spring.ConfigureWireMock;
import org.wiremock.spring.EnableWireMock;
import uk.gov.hmcts.reform.hmc.config.MessageSenderToTopicConfiguration;

@SpringBootTest(classes = Application.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@EnableWireMock(@ConfigureWireMock(extensions = WiremockFixtures.ConnectionClosedTransformer.class))
@AutoConfigureMockMvc
@ActiveProfiles("itest")
public class BaseTest {

    @MockitoBean
    protected MessageSenderToTopicConfiguration messageSenderToTopicConfiguration;

}
