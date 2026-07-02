package ec.edu.uteq.distribuidas.svcpedidos.repository;

import ec.edu.uteq.distribuidas.svcpedidos.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}