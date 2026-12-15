package org.pepe;

import java.util.List;

import org.eclipse.microprofile.faulttolerance.Fallback;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import jakarta.json.JsonArray;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.Response;

@Path("/series") // http://localhost:8080/series
public class TvMazeResource {
    @RestClient
    ISerieTVIdProxy proxy;
    @RestClient
    ISerieTVPerosnaProxy proxyPersona;
    @GET
    @Path("/{id}") // http://localhost:8080/series/1
    @Fallback(fallbackMethod = "getSerieTVbyIdFallback")
    public Response getSerieTVbyId(@PathParam("id") int id){
        return Response.ok(proxy.getSerieTVbyId(id)).build();
    }
    @GET
    @Path("/personas/{nombrePersona}") // http://localhost:8080/series/person
    public JsonArray getSerieTVbyPersonName(@PathParam("nombrePersona") String nombrePersona){
        return proxyPersona.getSerieTVbyNombrePersona(nombrePersona);
    }
    public Response getSerieTVbyIdFallback(int id){
        return Response.status(Response.Status.SERVICE_UNAVAILABLE).entity("Servicio no disponible").build();
    }
}
