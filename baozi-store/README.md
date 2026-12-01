# Baozi Store API

API REST desenvolvida em Java com Spring Boot para o trabalho de Desenvolvimento Web Back-End.

## Tecnologias

- Java 21
- Spring Boot 4
- Spring Data JPA
- H2 Database
- Maven
- Postman

## Executar

```bash
mvn spring-boot:run
```

## Dados iniciais

Na primeira execução, a aplicação cria:

- Cliente: Larissa Poliane de Lima Silva 5589414
- Produto: Pãozinho de Carne, R$ 12,50
- Pedido: 13 unidades

## Endpoints

### Clientes

- POST /clientes
- GET /clientes
- GET /clientes/{id}
- PUT /clientes/{id}
- DELETE /clientes/{id}

### Produtos

- POST /produtos
- GET /produtos
- GET /produtos/{id}
- PUT /produtos/{id}
- DELETE /produtos/{id}

### Pedidos

- POST /pedidos
- GET /pedidos
- GET /pedidos/{id}
- DELETE /pedidos/{id}
