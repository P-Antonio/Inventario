package com.Project.Web.Service;

import com.Kafka.Eventos.Events.VentaRealizadaEvent;
import com.Kafka.Eventos.ventas.ProductoVendidoDTO;
import com.Project.Web.Entity.Producto;
import com.Project.Web.Repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ProductoIMP implements IProductoService{

    @Autowired
    private ProductoRepository productoRepository;
    @Override
    public List<Producto> findAll() {
        return productoRepository.findAll();
    }

    @Override
    public Producto findById(Long id) {
        return productoRepository.findById(id).orElseThrow();
    }

    @Override
    public void save(Producto producto) {
        productoRepository.save(producto);
    }

    @Override
    public void deleteById(Long id) {
        productoRepository.deleteById(id);
    }

    @Override
    public void actualizarStockPorVenta(VentaRealizadaEvent event) {
        for (ProductoVendidoDTO productoVendido : event.getProductos()) {
            productoRepository.findById(productoVendido.getId().toString()).ifPresent(producto -> {
                int nuevoStock = producto.getStock() - productoVendido.getCantidad();
                producto.setStock(nuevoStock);
                productoRepository.save(producto);
            });
    }

    @Override
    public Page<Producto> findByMarcaLikeProductos(String marca, Pageable page) {
        return productoRepository.findByMarca(marca, page);
    }
}
