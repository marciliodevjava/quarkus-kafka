package mx.florinda.pagamento;

import java.math.BigDecimal;

public class PagamentosConfirmadoEvent {
    public Long pagamentoId;
    public Long pedidoId;
    public BigDecimal valor;

    public PagamentosConfirmadoEvent(Long pagamentoId, Long pedidoId, BigDecimal valor) {
        this.pagamentoId = pagamentoId;
        this.pedidoId = pedidoId;
        this.valor = valor;
    }

    public void setPagamentoId(Long pagamentoId) {
        this.pagamentoId = pagamentoId;
    }

    public void setPedidoId(Long pedidoId) {
        this.pedidoId = pedidoId;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public Long getPagamentoId() {
        return pagamentoId;
    }

    public Long getPedidoId() {
        return pedidoId;
    }

    public BigDecimal getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return "PagamentosConfirmadoEvent{" +
                "pagamentoId=" + pagamentoId +
                ", pedidoId=" + pedidoId +
                ", valor=" + valor +
                '}';
    }
}
