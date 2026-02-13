package uce.edu.ec.interfaces;

import java.util.List;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import uce.edu.ec.domain.Vehiculo;
import uce.edu.ec.service.VehiculoService;

@Path("/vehiculos")
public class VehiculoResource {
    
    @Inject
    VehiculoService vService;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @RolesAllowed("admin")
    public List<Vehiculo> obtenerTodos(){
        return vService.mostrarTodos();
    }


    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @RolesAllowed("admin")
    public Response guardarVehiculo(Vehiculo vehiculo){
        vService.guardarVehiculo(vehiculo);
        return Response.status(201).build();
    }

}


