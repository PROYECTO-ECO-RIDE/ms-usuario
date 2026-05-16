package com.ecoride.ms_usuario.config;

import com.ecoride.ms_usuario.model.Usuario;
import com.ecoride.ms_usuario.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(UsuarioRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new Usuario(null, "victor_admin", "victor@ecoride.cl", "12345", "ADMIN", true));
                repository.save(new Usuario(null, "benja_user", "benja@ecoride.cl", "12345", "PASAJERO", true));
                System.out.println("Base de datos de Usuarios inicializada con éxito.");
            }
        };
    }
}