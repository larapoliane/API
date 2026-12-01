package com.baozi.store.config;

import com.baozi.store.model.Cliente;
import com.baozi.store.model.Pedido;
import com.baozi.store.model.Produto;
import com.baozi.store.repository.ClienteRepository;
import com.baozi.store.repository.PedidoRepository;
import com.baozi.store.repository.ProdutoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDate;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner carregarDados(ClienteRepository clienteRepository,
                                    ProdutoRepository produtoRepository,
                                    PedidoRepository pedidoRepository) {
        return args -> {
            if (clienteRepository.count() == 0) {
                Cliente cliente = clienteRepository.save(
                        new Cliente("Larissa Poliane de Lima Silva 5589414", LocalDate.of(2026, 12, 1)));
                Produto produto = produtoRepository.save(
                        new Produto("Pãozinho de Carne", new BigDecimal("12.50"), true));
                pedidoRepository.save(new Pedido(cliente, produto, 13));
            }
        };
    }
}
