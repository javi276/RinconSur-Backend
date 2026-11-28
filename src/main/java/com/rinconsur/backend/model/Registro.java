package com.rinconsur.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "registros")
public class Registro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Integer accesoEntradaId;
    private String sexo;
    private Boolean acompanado;
    private String tipoAcompanante;
    private String sexoAcompanante;
    private String rangoEtario;
    private String checkIn;
    private String encargado;
    private String tienda;
    private String turno;
    private String fotoUri;
    private Integer accesoSalidaId;
    private String checkOut;
    private Boolean compro;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getAccesoEntradaId() { return accesoEntradaId; }
    public void setAccesoEntradaId(Integer accesoEntradaId) { this.accesoEntradaId = accesoEntradaId; }
    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }
    public Boolean getAcompanado() { return acompanado; }
    public void setAcompanado(Boolean acompanado) { this.acompanado = acompanado; }
    public String getTipoAcompanante() { return tipoAcompanante; }
    public void setTipoAcompanante(String tipoAcompanante) { this.tipoAcompanante = tipoAcompanante; }
    public String getSexoAcompanante() { return sexoAcompanante; }
    public void setSexoAcompanante(String sexoAcompanante) { this.sexoAcompanante = sexoAcompanante; }
    public String getRangoEtario() { return rangoEtario; }
    public void setRangoEtario(String rangoEtario) { this.rangoEtario = rangoEtario; }
    public String getCheckIn() { return checkIn; }
    public void setCheckIn(String checkIn) { this.checkIn = checkIn; }
    public String getEncargado() { return encargado; }
    public void setEncargado(String encargado) { this.encargado = encargado; }
    public String getTienda() { return tienda; }
    public void setTienda(String tienda) { this.tienda = tienda; }
    public String getTurno() { return turno; }
    public void setTurno(String turno) { this.turno = turno; }
    public String getFotoUri() { return fotoUri; }
    public void setFotoUri(String fotoUri) { this.fotoUri = fotoUri; }
    public Integer getAccesoSalidaId() { return accesoSalidaId; }
    public void setAccesoSalidaId(Integer accesoSalidaId) { this.accesoSalidaId = accesoSalidaId; }
    public String getCheckOut() { return checkOut; }
    public void setCheckOut(String checkOut) { this.checkOut = checkOut; }
    public Boolean getCompro() { return compro; }
    public void setCompro(Boolean compro) { this.compro = compro; }
}
