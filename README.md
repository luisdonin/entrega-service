# entrega-service

Serviço de entrega do Projeto Prático 2 (TSIN36B).

Consome a fila `fila.entrega`, simula a disponibilização dos produtos para entrega (código de rastreio fictício) e publica o e-mail com os dados da entrega em `fila.email`.

## Filas

- Consome: `fila.entrega`
- Publica: `fila.email`

Porta: `8086`
