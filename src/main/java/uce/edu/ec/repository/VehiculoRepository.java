package uce.edu.ec.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import uce.edu.ec.domain.Vehiculo;


@ApplicationScoped
public class VehiculoRepository implements PanacheRepository<Vehiculo>{
    
}
