package com.example.catalogovideojuegos

/**
 * Representa un videojuego del catálogo.
 *
 * @property titulo     Nombre del juego.
 * @property plataforma Consola o sistema en el que se juega.
 * @property imagen     Portada del juego. Aquí usamos un emoji como portada para
 *                      que el proyecto funcione sin archivos de imagen externos.
 *                      Para usar imágenes reales, cambia este campo por un
 *                      `@DrawableRes Int` y píntalo con `Image(painterResource(...))`.
 */
data class Game(
    val titulo: String,
    val plataforma: String,
    val imagen: String
)

/** Lista de ejemplo con 10 videojuegos. */
val gameList = listOf(
    Game("The Legend of Zelda: Tears of the Kingdom", "Nintendo Switch", "🗡️"),
    Game("God of War Ragnarök", "PlayStation 5", "🪓"),
    Game("Halo Infinite", "Xbox Series X", "🪖"),
    Game("Elden Ring", "PC / PS5 / Xbox", "💍"),
    Game("Super Mario Bros. Wonder", "Nintendo Switch", "🍄"),
    Game("Cyberpunk 2077", "PC", "🤖"),
    Game("Red Dead Redemption 2", "PlayStation 4", "🤠"),
    Game("Forza Horizon 5", "Xbox Series X", "🏎️"),
    Game("Minecraft", "Multiplataforma", "⛏️"),
    Game("Hollow Knight", "Nintendo Switch", "🐛")
)
