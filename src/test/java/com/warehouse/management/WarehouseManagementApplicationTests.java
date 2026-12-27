package com.warehouse.management;

import com.warehouse.management.config.TestcontainersConfig;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@SpringBootTest
@Import(TestcontainersConfig.class)
class WarehouseManagementApplicationTests {

	@Test
	void contextLoads() {
	}

}
