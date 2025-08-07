package com.Empresa.Web.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Builder;
import lombok.Data;
@Embeddable
public class Direccion {

    private String calle;
    private String localidad;
    
    @Column(name = "Codigo_Postal")
    private String codigoPostal;

    private String pais;
}
