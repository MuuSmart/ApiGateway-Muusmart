# MuuSmart API Gateway

Este proyecto es el API Gateway para la aplicación MuuSmart, construido con Spring Cloud Gateway. Actúa como un punto de entrada único para todos los microservicios, gestionando el enrutamiento, la seguridad y otras preocupaciones transversales.

## Descripción

El API Gateway es responsable de enrutar las solicitudes entrantes a los microservicios apropiados. También aplica un filtro de autenticación para proteger las rutas que lo requieren, asegurando que solo las solicitudes con un token JWT válido puedan acceder a los recursos protegidos.

## Características

-   **Enrutamiento Dinámico**: Configuración de rutas basada en `application.yml` para redirigir el tráfico a los microservicios correspondientes.
-   **Autenticación Centralizada**: Un filtro personalizado (`AuthHeaderFilter`) que propaga el encabezado de autorización a los servicios de destino.
-   **Integración con Spring Cloud**: Utiliza componentes de Spring Cloud para una configuración y gestión sencillas.

## Rutas de los Microservicios

| ID del Servicio  | URI Local             | Predicado de Ruta | Filtros Aplicados      |
| ---------------- | --------------------- | ----------------- | ---------------------- |
| `iam-service`    | `http://localhost:8081` | `/auth/**`        | `StripPrefix=0`        |
| `animal-service` | `http://localhost:8082` | `/animals/**`     | `AuthHeaderFilter`, `StripPrefix=0` |
| `health-service` | `http://localhost:8083` | `/health/**`      | `AuthHeaderFilter`, `StripPrefix=0` |

## Filtros

### AuthHeaderFilter

Este filtro personalizado se aplica a las rutas que requieren autenticación. Su función es tomar el encabezado `Authorization` de la solicitud original y pasarlo sin modificaciones a la solicitud que se envía al microservicio de destino. Esto asegura que el token JWT emitido por el `iam-service` se propague correctamente a los demás servicios para su validación.

## Configuración

1.  **Requisitos Previos**:
    -   Java 21 o superior.
    -   Maven 3.x.

2.  **Ejecución**:
    -   Clona el repositorio.
    -   Asegúrate de que los microservicios (`iam-service`, `animal-service`, `health-service`) se estén ejecutando en los puertos configurados.
    -   Ejecuta el API Gateway usando el siguiente comando de Maven:
        ```bash
        mvn spring-boot:run
        ```

## URL del Repositorio

Puedes encontrar el código fuente en el siguiente repositorio de GitHub:
[https://github.com/MuuSmart/ApiGateway-Muusmart.git](https://github.com/MuuSmart/ApiGateway-Muusmart.git)

