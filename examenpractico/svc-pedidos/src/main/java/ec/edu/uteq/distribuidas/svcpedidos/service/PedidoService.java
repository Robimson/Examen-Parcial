package ec.edu.uteq.distribuidas.svcpedidos.service;

import ec.edu.uteq.distribuidas.svcpedidos.model.ItemPedido;
import ec.edu.uteq.distribuidas.svcpedidos.model.Pedido;
import ec.edu.uteq.distribuidas.svcpedidos.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PedidoService {

    private final PedidoRepository repository;

    public PedidoService(PedidoRepository repository) {
        this.repository = repository;
    }

    public List<Pedido> listar() {
        return repository.findAll();
    }

    public Optional<Pedido> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Pedido guardar(Pedido pedido) {

        double subtotal = 0;

        for (ItemPedido item : pedido.getItems()) {
            subtotal += item.getCantidad() * item.getPrecio();
        }

        pedido.setSubtotal(subtotal);
        pedido.setEstado("CREADO");

        return repository.save(pedido);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}