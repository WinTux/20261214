package org.pepe;

import java.util.List;

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import jakarta.json.JsonArray;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;

@RegisterRestClient(baseUri = "https://api.tvmaze.com")
@Path("/search") // https://api.tvmaze.com/search
public interface ISerieTVPerosnaProxy {
    @GET
    @Path("/people") // https://api.tvmaze.com/search/people?q=nombrePersona
    JsonArray getSerieTVbyNombrePersona(@QueryParam("q") String nombrePersona);
}
