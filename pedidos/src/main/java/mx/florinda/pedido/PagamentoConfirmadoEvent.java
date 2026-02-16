package mx.florinda.pedido;

public class PagamentoConfirmadoEvent {
    public Long pagamentoId;
    public Long pedidoId;

    public void setPagamentoId(Long pagamentoId) {
        this.pagamentoId = pagamentoId;
    }

    public void setPedidoId(Long pedidoId) {
        this.pedidoId = pedidoId;
    }

    public Long getPagamentoId() {
        return pagamentoId;
    }

    public Long getPedidoId() {
        return pedidoId;
    }

    @Override
    public String toString() {
        return "PagamentoConfirmadoEvent{" +
                "pagamentoId=" + pagamentoId +
                ", pedidoId=" + pedidoId +
                '}';
    }
}
