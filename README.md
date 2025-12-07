# 💱 Conversor de Monedas en Java

Este proyecto es un conversor de monedas desarrollado en **Java**, que permite convertir valores entre distintas monedas en tiempo real utilizando una API externa.

---

## 🚀 Funcionalidades

El programa permite realizar las siguientes conversiones:

- USD → ARS (Dólar a Peso Argentino)
- ARS → USD (Peso Argentino a Dólar)
- USD → BRL (Dólar a Real Brasileño)
- BRL → USD (Real Brasileño a Dólar)
- USD → COP (Dólar a Peso Colombiano)
- COP → USD (Peso Colombiano a Dólar)

---

## 🛠️ Tecnologías utilizadas

- Java
- HttpClient (para consumir la API)
- Gson (para procesar JSON)

---

## 📦 Estructura del proyecto

```bash
src/
 ├── Principal.java          # Menú principal y control del programa
 ├── ConsultaMoneda.java     # Lógica para consultar la API
 └── Monedas.java            # Record para mapear los datos de la API
