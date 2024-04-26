package org.utl.dsm.rest;

import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.Application;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("zodiaco")
public class zodicacoPerron extends Application {

    @Path("caballero")
    @Produces(MediaType.APPLICATION_JSON)
    @GET
    public Response saludarGeneracion(@QueryParam("nombre") @DefaultValue("") String nombre,
            @QueryParam("mes") @DefaultValue("0") int mes,
            @QueryParam("dia") @DefaultValue("0") int dia) {
        String signo = "";
        String caballero = "";

        if ((mes == 1 && dia >= 20) || (mes == 2 && dia <= 18)) {
            signo = "Acuario";
            caballero = "Camus";
        } else if ((mes == 2 && dia >= 19) || (mes == 3 && dia <= 20)) {
            signo = "Piscis";
            caballero = "Afrodita";
        } else if ((mes == 3 && dia >= 21) || (mes == 4 && dia <= 19)) {
            signo = "Aries";
            caballero = "Mu";
        } else if ((mes == 4 && dia >= 20) || (mes == 5 && dia <= 20)) {
            signo = "Tauro";
            caballero = "Aldebarán";
        } else if ((mes == 5 && dia >= 21) || (mes == 6 && dia <= 20)) {
            signo = "Géminis";
            caballero = "Saga";
        } else if ((mes == 6 && dia >= 21) || (mes == 7 && dia <= 22)) {
            signo = "Cáncer";
            caballero = "Deathmask";
        } else if ((mes == 7 && dia >= 23) || (mes == 8 && dia <= 22)) {
            signo = "Leo";
            caballero = "Aioria";
        } else if ((mes == 8 && dia >= 23) || (mes == 9 && dia <= 22)) {
            signo = "Virgo";
            caballero = "Shaka";
        } else if ((mes == 9 && dia >= 23) || (mes == 10 && dia <= 22)) {
            signo = "Libra";
            caballero = "Dohko";
        } else if ((mes == 10 && dia >= 23) || (mes == 11 && dia <= 21)) {
            signo = "Escorpio";
            caballero = "Milo";
        } else if ((mes == 11 && dia >= 22) || (mes == 12 && dia <= 21)) {
            signo = "Sagitario";
            caballero = "Aioros";
        } else if ((mes == 12 && dia >= 22) || (mes == 1 && dia <= 19)) {
            signo = "Capricornio";
            caballero = "Shura";
        }

        String out = """
                 {"result":"Hola %s, tu signo zodiacal es %s y tu Caballero Dorado  correspondiente es %s"}
                 """;

        out = String.format(out, nombre, signo, caballero);

        return Response.status(Response.Status.OK).entity(out).build();
    }
}
