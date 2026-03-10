# Challenge ONE - Badge Conversor 🪙

Este proyecto es una aplicación de consola en Java diseñada para realizar conversiones de divisas en tiempo real. Forma parte del desafío "Conversor de Monedas" del programa Oracle Next Education (ONE) en colaboración con Alura Latam.

## 🚀 Funcionalidades

El sistema cuenta con un menú interactivo que permite al usuario realizar las siguientes conversiones utilizando tasas de cambio actualizadas:

* Dólar Estadounidense (USD) a Peso Chileno (CLP)
* Peso Chileno (CLP) a Dólar Estadounidense (USD)
* Dólar Estadounidense (USD) a Peso Colombiano (COP)
* Peso Colombiano (COP) a Dólar Estadounidense (USD)
* Dólar Estadounidense (USD) a Sol Peruano (PEN)
* Sol Peruano (PEN) a Dólar Estadounidense (USD)

## 🛠️ Tecnologías Utilizadas

* **Lenguaje:** Java (JDK 25)
* **Entorno de Desarrollo:** IntelliJ IDEA 2025
* **Librería Externa:** [Gson 2.13.2](https://github.com/google/gson) (para el manejo y parseo de respuestas JSON)
* **API:** [ExchangeRate-API](https://www.exchangerate-api.com/) para obtener los tipos de cambio actuales mediante `HttpClient` y `HttpRequest`.

## ⚙️ Estructura del Proyecto

El código fuente está organizado bajo el paquete base `com.aluracursos.badgeconversor`, dividiendo la lógica en dos módulos principales:
* `calculos`: Contiene la clase encargada de la conexión HTTP con la API, el manejo de excepciones y el análisis de la respuesta JSON.
* `principal`: Contiene la clase `Principal` con el método `main`, encargada de la interfaz de usuario por consola y el flujo del programa.

## 💻 Instalación y Uso

1.  Clona este repositorio en tu máquina local.
2.  Abre el proyecto en IntelliJ IDEA.
3.  Asegúrate de tener configurado el JDK 25.
4.  Agrega la librería Gson 2.13.2 a las dependencias de tu proyecto (`Project Structure` > `Modules` > `Dependencies`).
5.  Ejecuta la clase `Principal.java` para iniciar la aplicación en la terminal.

---
## 👨‍💻 Autor

**Leonardo Justo Panta Labán** *| Estudiante de Ingeniería de Software* 
* [LinkedIn](https://www.linkedin.com/in/leonardopanta/)
* [GitHub](https://github.com/LordPanda04)

---
*Proyecto desarrollado para el Challenge ONE - Backend Java.*