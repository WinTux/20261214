package org.pepe;

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@RegisterRestClient(baseUri = "https://api.tvmaze.com")
@Path("/shows") // https://api.tvmaze.com/shows
public interface ISerieTVIdProxy {
    @GET
    @Path("/{id}") // https://api.tvmaze.com/shows/1
    SerieTV getSerieTVbyId(@PathParam("id") int id);
}
