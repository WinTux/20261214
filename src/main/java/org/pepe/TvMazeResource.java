package org.pepe;

import java.util.List;

import org.eclipse.microprofile.rest.client.inject.RestClient;

import jakarta.json.JsonArray;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("/series") // http://localhost:8080/series
public class TvMazeResource {
    @RestClient
    ISerieTVIdProxy proxy;
    @RestClient
    ISerieTVPerosnaProxy proxyPersona;
    @GET
    @Path("/{id}") // http://localhost:8080/series/1
    public SerieTV getSerieTVbyId(@PathParam("id") int id){
        return proxy.getSerieTVbyId(id);
    }
    @GET
    @Path("/personas/{nombrePersona}") // http://localhost:8080/series/person
    public JsonArray getSerieTVbyPersonName(@PathParam("nombrePersona") String nombrePersona){
        return proxyPersona.getSerieTVbyNombrePersona(nombrePersona);
    }
}
