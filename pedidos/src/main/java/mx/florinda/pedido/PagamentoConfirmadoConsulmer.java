package mx.florinda.pedido;

import io.quarkus.hibernate.reactive.panache.Panache;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.reactive.messaging.Incoming;

@ApplicationScoped
public class PagamentoConfirmadoConsulmer {

    @Incoming("pagamentosConfirmados")
    public Uni<Void> consume(PagamentoConfirmadoEvent event) {
        return Panache.withTransaction(() -> {
            return Pedido.<Pedido>findById(event.pedidoId).onItem().ifNotNull().invoke(pedido -> {
                pedido.status = StatusPedido.PAGO;
                pedido.toString();
            });
        }).replaceWithVoid();
    }
}
