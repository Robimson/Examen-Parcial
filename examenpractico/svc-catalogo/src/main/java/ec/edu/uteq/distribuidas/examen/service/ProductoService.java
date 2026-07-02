package ec.edu.uteq.distribuidas.examen.service;

import ec.edu.uteq.distribuidas.examen.model.Producto;
import ec.edu.uteq.distribuidas.examen.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    public List<Producto> listar() {
        return repository.findAll();
    }

    public Optional<Producto> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Producto guardar(Producto producto) {
        if (repository.existsBySku(producto.getSku())) {
            throw new RuntimeException("SKU duplicado");
        }
        return repository.save(producto);
    }

    public Producto actualizar(Long id, Producto producto) {
        Producto existente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        existente.setSku(producto.getSku());
        existente.setNombre(producto.getNombre());
        existente.setPrecio(producto.getPrecio());
        existente.setStock(producto.getStock());

        return repository.save(existente);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}