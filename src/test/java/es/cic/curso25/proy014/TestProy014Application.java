package es.cic.curso25.proy014;

import org.springframework.boot.SpringApplication;

public class TestProy014Application {

	public static void main(String[] args) {
		SpringApplication.from(Proy014Application::main).with(TestcontainersConfiguration.class).run(args);
	}

}
