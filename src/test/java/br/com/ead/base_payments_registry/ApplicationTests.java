package br.com.ead.base_payments_registry;

import static org.assertj.core.api.BDDAssertions.then;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.data.redis.connection.RedisConnectionFactory;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ApplicationTests {

	@Autowired
	private ApplicationContext applicationContext;

	@Autowired
	private RedisConnectionFactory redisConnectionFactory;

	@Test
	@DisplayName("Should load application context when bootstrapping registry server")
	void ShouldLoadApplicationContextWhenBootstrappingRegistryServer() {
		// given the registry server auto-configuration
		// when Spring Boot initializes the context
		// then the application context must be available
		then(applicationContext).isNotNull();
	}

	@Test
	@DisplayName("Should reach Redis when cache configuration is applied")
	void ShouldReachRedisWhenCacheConfigurationIsApplied() {
		// given a redis connection configured via application.yml
		try (var connection = redisConnectionFactory.getConnection()) {
			// when the registry pings redis
			var ping = connection.ping();

			// then redis responds confirming connectivity
			then(ping).isEqualTo("PONG");
		}
	}

}
