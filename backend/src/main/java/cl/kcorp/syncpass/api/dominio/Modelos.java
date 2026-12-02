package cl.kcorp.syncpass.api.dominio;

import java.util.List;

/**
 * Modelo de lectura que expone la API. Los nombres de los campos JSON son
 * camelCase; la base de datos usa snake_case y el mapeo ocurre en los
 * repositorios.
 */
public final class Modelos {

    private Modelos() {
    }

    public record Responsable(
        int idUsuario,
        String nombre,
        String correo,
        String rol
    ) {
    }

    public record Proyecto(
        int idProyecto,
        int idCoordinador,
        int idUnidad,
        int idArea,
        String titulo,
        String descripcion,
        String fechaInicio,
        String fechaTermino,
        String estado,
        List<Responsable> docentes,
        List<Responsable> voluntarios,
        String creadoPor,
        String creadoEn
    ) {
    }

    public record Evento(
        int idEvento,
        int idProyecto,
        String nombre,
        String descripcion,
        String fechaInicio,
        String fechaTermino,
        int cuposMaximos,
        String recinto,
        String direccion,
        String region,
        String comuna,
        Double latitud,
        Double longitud,
        int radioValidacionMetros,
        String estado,
        String proyectoTitulo,
        List<Responsable> responsables,
        String creadoPor,
        String creadoEn
    ) {
    }

    public record Asistencia(
        int idAsistencia,
        int idInscripcion,
        String fechaMarcacion,
        Double latitud,
        Double longitud,
        String estadoValidacion,
        String estadoSincronizacion,
        String identificadorOperacion,
        String registradoPor
    ) {
    }

    public record Encuesta(
        int idEncuesta,
        int idInscripcion,
        int calificacion,
        String utilidad,
        String comentarios,
        String identificadorOperacion
    ) {
    }

    public record Inscripcion(
        int idInscripcion,
        int idUsuario,
        int idEvento,
        String estado,
        String fechaInscripcion,
        String nombreUsuario,
        String correoUsuario,
        Asistencia asistencia,
        Encuesta encuesta
    ) {
    }

    public record MetricasEvento(
        int idEvento,
        int totalInscritos,
        int totalAsistencias,
        int porcentajeAsistencia,
        int encuestasRespondidas,
        int porcentajeEncuestas,
        double satisfaccionPromedio,
        List<String> comentarios
    ) {
    }

    public record UsuarioItem(
        int idUsuario,
        int idRol,
        String nombreUsuario,
        String nombreMostrar,
        String correo,
        String rol,
        String estado
    ) {
    }

    public record RolItem(
        int idRol,
        String nombre,
        String descripcion
    ) {
    }
}
