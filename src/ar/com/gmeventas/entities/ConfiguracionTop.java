package ar.com.gmeventas.entities;

public class ConfiguracionTop {

    private Integer id;
    private Integer orderMaximo;
    private Double importeMaximo;
    private Double importeMaximoPanificados;
    private Double importeMinimo;
    private Integer multiplo;
    private Double importeTotalPorDefectoParaFacturar;

    public ConfiguracionTop() {
    }

    public ConfiguracionTop(Integer id, Integer orderMaximo, Double importeMaximo,
            Double importeMaximoPanificados, Double importeMinimo, Integer multiplo,
            Double importeTotalPorDefectoParaFacturar) {
        this.id = id;
        this.orderMaximo = orderMaximo;
        this.importeMaximo = importeMaximo;
        this.importeMaximoPanificados = importeMaximoPanificados;
        this.importeMinimo = importeMinimo;
        this.multiplo = multiplo;
        this.importeTotalPorDefectoParaFacturar = importeTotalPorDefectoParaFacturar;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getOrderMaximo() {
        return orderMaximo;
    }

    public void setOrderMaximo(Integer orderMaximo) {
        this.orderMaximo = orderMaximo;
    }

    public Double getImporteMaximo() {
        return importeMaximo;
    }

    public void setImporteMaximo(Double importeMaximo) {
        this.importeMaximo = importeMaximo;
    }

    public Double getImporteMaximoPanificados() {
        return importeMaximoPanificados;
    }

    public void setImporteMaximoPanificados(Double importeMaximoPanificados) {
        this.importeMaximoPanificados = importeMaximoPanificados;
    }

    public Double getImporteMinimo() {
        return importeMinimo;
    }

    public void setImporteMinimo(Double importeMinimo) {
        this.importeMinimo = importeMinimo;
    }

    public Integer getMultiplo() {
        return multiplo;
    }

    public void setMultiplo(Integer multiplo) {
        this.multiplo = multiplo;
    }

    public Double getImporteTotalPorDefectoParaFacturar() {
        return importeTotalPorDefectoParaFacturar;
    }

    public void setImporteTotalPorDefectoParaFacturar(Double importeTotalPorDefectoParaFacturar) {
        this.importeTotalPorDefectoParaFacturar = importeTotalPorDefectoParaFacturar;
    }

}
