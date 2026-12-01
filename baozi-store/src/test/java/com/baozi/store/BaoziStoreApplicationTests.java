package com.baozi.store;

import com.baozi.store.repository.ClienteRepository;
import com.baozi.store.repository.PedidoRepository;
import com.baozi.store.repository.ProdutoRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class BaoziStoreApplicationTests {

	@Autowired
	private ClienteRepository clienteRepository;

	@Autowired
	private ProdutoRepository produtoRepository;

	@Autowired
	private PedidoRepository pedidoRepository;

	@Test
	void contextoECargaInicialDevemFuncionar() {
		assertThat(clienteRepository.count()).isEqualTo(1);
		assertThat(produtoRepository.count()).isEqualTo(1);
		assertThat(pedidoRepository.count()).isEqualTo(1);
	}
}
