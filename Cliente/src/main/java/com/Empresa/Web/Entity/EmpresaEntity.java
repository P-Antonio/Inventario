package com.Empresa.Web.Entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Fetch;

import java.util.List;

@Entity (name = "EmpresaEntity")
@Table (name = "Empresas")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class EmpresaEntity {

    @Id
    private Long NIT;
    @Column (name = "Nombre_Empresa")
    private String nombreEmpresa;


    @ElementCollection
    @JoinTable(name = "Direcciones", joinColumns = @JoinColumn(name = "Empresa_NIT"))
    @Embedded
    private List<Direccion> direccion;

    @OneToMany (targetEntity = FacturasEntity.class, fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    @JoinColumn (name = "Facturas_Id")
    private List<FacturasEntity> compras;

    public EmpresaEntity(CrearEmpresa empresa) {
        this.NIT = empresa.NIT();
        this.nombreEmpresa = empresa.nombreEmpresa();
        this.direccion = empresa.direccion();
    }
}
