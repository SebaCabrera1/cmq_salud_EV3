package cl.cmqsalud.app.model

/**
 * RF08 — Notificación dirigida a un usuario sobre algo que debe saber
 * (documento aprobado o rechazado, documento nuevo por revisar).
 */
data class Notificacion(
    val id: Int,
    val mensaje: String,  // texto que ve el usuario, ej.: "Tu documento Certificado fue aprobado"
    val fecha: String,
    val leida: Boolean = false, // pasa a true cuando el usuario toca la notificación
    val destinatarioId: Int = 0 // a quién le llega (cada usuario ve solo las suyas)
)

/** Control de acceso: deja solo las notificaciones de ese usuario (nadie ve las ajenas). */
fun notificacionesDe(lista: List<Notificacion>, usuarioId: Int): List<Notificacion> =
    lista.filter { it.destinatarioId == usuarioId }

/** Cuántas notificaciones sin leer tiene ese usuario (se muestra como contador en el menú). */
fun contarNoLeidas(lista: List<Notificacion>, usuarioId: Int): Int =
    lista.count { it.destinatarioId == usuarioId && !it.leida }

/**
 * A quiénes avisar cuando [subidoPor] sube un documento: los Administrativos
 * (quienes lo deben revisar), sin incluir a quien lo subió.
 */
fun destinatariosDeDocumentoNuevo(usuarios: List<Usuario>, subidoPor: Usuario): List<Usuario> =
    usuarios.filter { it.rol == "Administrativo" && it.id != subidoPor.id }
