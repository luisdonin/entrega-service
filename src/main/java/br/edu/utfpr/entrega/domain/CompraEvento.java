package br.edu.utfpr.entrega.domain;

import java.util.List;

public record CompraEvento(Long compraId, double valor, List<ItemCompra> itens) {
}
