package com.example.APISuraG8ResportesEstadisticos.modelos;

import jakarta.persistence.*;

@Entity
@Table(name = "Reportes")
public class Reporte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)


    private Integer id;
    private Double notafinal;
    private String desempeño;
    private String asistenciatotal;
    private String promedioCurso;
    private Integer cantidadUsuarios;
    private Integer CantidadCursos;
    private String asistenciaCursos;
    private Double promedioNotaCurso;
    private String cursoopular;
    private String cursoMenospopular;
    private Integer cantidadusuarioCurso;
    private Double promedioUsuarioAprobadoscurso;
    private  Double promedioMatriculas;
    private String calificacionDocente;
    private Double cantidadHorascurso;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Double getNotafinal() {
        return notafinal;
    }

    public void setNotafinal(Double notafinal) {
        this.notafinal = notafinal;
    }

    public String getDesempeño() {
        return desempeño;
    }

    public void setDesempeño(String desempeño) {
        this.desempeño = desempeño;
    }

    public String getAsistenciatotal() {
        return asistenciatotal;
    }

    public void setAsistenciatotal(String asistenciatotal) {
        this.asistenciatotal = asistenciatotal;
    }

    public String getPromedioCurso() {
        return promedioCurso;
    }

    public void setPromedioCurso(String promedioCurso) {
        this.promedioCurso = promedioCurso;
    }

    public Integer getCantidadUsuarios() {
        return cantidadUsuarios;
    }

    public void setCantidadUsuarios(Integer cantidadUsuarios) {
        this.cantidadUsuarios = cantidadUsuarios;
    }

    public Integer getCantidadCursos() {
        return CantidadCursos;
    }

    public void setCantidadCursos(Integer cantidadCursos) {
        CantidadCursos = cantidadCursos;
    }

    public String getAsistenciaCursos() {
        return asistenciaCursos;
    }

    public void setAsistenciaCursos(String asistenciaCursos) {
        this.asistenciaCursos = asistenciaCursos;
    }

    public Double getPromedioNotaCurso() {
        return promedioNotaCurso;
    }

    public void setPromedioNotaCurso(Double promedioNotaCurso) {
        this.promedioNotaCurso = promedioNotaCurso;
    }

    public String getCursoopular() {
        return cursoopular;
    }

    public void setCursoopular(String cursoopular) {
        this.cursoopular = cursoopular;
    }

    public String getCursoMenospopular() {
        return cursoMenospopular;
    }

    public void setCursoMenospopular(String cursoMenospopular) {
        this.cursoMenospopular = cursoMenospopular;
    }

    public Integer getCantidadusuarioCurso() {
        return cantidadusuarioCurso;
    }

    public void setCantidadusuarioCurso(Integer cantidadusuarioCurso) {
        this.cantidadusuarioCurso = cantidadusuarioCurso;
    }

    public Double getPromedioUsuarioAprobadoscurso() {
        return promedioUsuarioAprobadoscurso;
    }

    public void setPromedioUsuarioAprobadoscurso(Double promedioUsuarioAprobadoscurso) {
        this.promedioUsuarioAprobadoscurso = promedioUsuarioAprobadoscurso;
    }

    public Double getPromedioMatriculas() {
        return promedioMatriculas;
    }

    public void setPromedioMatriculas(Double promedioMatriculas) {
        this.promedioMatriculas = promedioMatriculas;
    }

    public String getCalificacionDocente() {
        return calificacionDocente;
    }

    public void setCalificacionDocente(String calificacionDocente) {
        this.calificacionDocente = calificacionDocente;
    }

    public Double getCantidadHorascurso() {
        return cantidadHorascurso;
    }

    public void setCantidadHorascurso(Double cantidadHorascurso) {
        this.cantidadHorascurso = cantidadHorascurso;
    }
}
