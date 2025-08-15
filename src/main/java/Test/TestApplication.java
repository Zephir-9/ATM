package Test;

import Service.InputATM;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class TestApplication {

	public static void main(String[] args) {
		SpringApplication.run(TestApplication.class, args);
		InputATM inputATM = new InputATM();

		inputATM.enterATM();
	}
}
