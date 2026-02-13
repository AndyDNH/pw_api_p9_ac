package uce.edu.ec.service;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import uce.edu.ec.domain.Vehiculo;
import uce.edu.ec.repository.VehiculoRepository;

@ApplicationScoped
public class VehiculoService {
    
    @Inject
    VehiculoRepository vehiculoRepository;
    

    public List<Vehiculo> mostrarTodos(){
        return vehiculoRepository.listAll();
    }


    public void guardarVehiculo(Vehiculo vehiculo) {
        vehiculoRepository.persist(vehiculo);
    }



}
