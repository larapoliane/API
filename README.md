# API

# Baozi Store - API REST

API desenvolvida com Java, Spring Boot, Spring Data JPA e banco H2 para o trabalho de Desenvolvimento Web Back-End.

## Executar

```bash
cd baozi-store
mvn spring-boot:run
```

A API fica disponível em `http://localhost:8080`.

## Endpoints

| Entidade | Criar | Listar | Consultar por ID | Atualizar | Excluir |
|---|---|---|---|---|---|
| Cliente | `POST /clientes` | `GET /clientes` | `GET /clientes/{id}` | `PUT /clientes/{id}` | `DELETE /clientes/{id}` |
| Produto | `POST /produtos` | `GET /produtos` | `GET /produtos/{id}` | `PUT /produtos/{id}` | `DELETE /produtos/{id}` |
| Pedido | `POST /pedidos` | `GET /pedidos` | `GET /pedidos/{id}` | — | `DELETE /pedidos/{id}` |

Exemplos de JSON:

```json
{"nome":"Larissa Poliane de Lima Silva 5589414","clienteDesde":"2026-12-01"}
```

```json
{"nome":"Pãozinho de Carne","preco":12.50,"estoque":true}
```

```json
{"clienteId":1,"produtoId":1,"quantidade":13}
```
