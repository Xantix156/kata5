# Kata 5 - Balanceo de carga dinámico con NGINX y Consul

## Objetivo

Configurar NGINX como punto de entrada para dos grupos de réplicas de un servicio de Fibonacci. Consul registra las instancias, comprueba su salud y ofrece su descubrimiento mediante DNS SRV. El objetivo es observar el reparto de peticiones y los cambios de réplicas sin modificar ni recargar NGINX durante la prueba.

## Estado actual

La configuración incluye dos rutas y dos upstream. 

## Requisitos

- JDK 25 y Maven, o IntelliJ IDEA con soporte Maven.
- Docker Desktop y Docker Compose, con el motor de contenedores en marcha.
- Bash, por ejemplo Git Bash en Windows, para ejecutar `start.sh`.
- Javalin 7.2.4 y Gson 2.14.0, gestionados por Maven.
- Consul `hashicorp/consul:2.1.0` y NGINX `nginx:stable`, definidos en Compose. La etiqueta `stable` no fija una versión concreta: comprueba la versión con `docker compose exec nginx nginx -v`; el guion exige NGINX de código abierto 1.27.3 o posterior.

## Estructura del proyecto

- `fibonacci-service`: servicio Java. `Main` recibe los argumentos de arranque y `Webservice` atiende peticiones, calcula Fibonacci y registra la instancia en Consul.
- `fibonacci-client`: cliente Java que consulta las dos rutas y muestra el identificador de la réplica y la respuesta.
- `load-balancer/compose.yaml`: contenedores de Consul y NGINX.
- `load-balancer/webservice.conf`: upstreams dinámicos y rutas públicas de NGINX.
- `load-balancer/start.sh`: arranque de los contenedores y cuatro procesos Java.

## Topología y puertos

| Ruta pública | Upstream | Nombre previsto en Consul | Réplicas iniciales |
| --- | --- | --- | --- |
| `/api/v1/fibonacci/` | `fibonacci_1` | `fibonacci_service_v1` | `f1`: 8081, `f2`: 8082 |
| `/api/v2/fibonacci/` | `fibonacci_2` | `fibonacci_service_v2` | `f3`: 8083, `f4`: 8084 |


## Compilación y ejecución

Desde la raíz del proyecto, en Bash:

```bash
mvn -f fibonacci-service/pom.xml package
mvn -f fibonacci-client/pom.xml package
```
Se cuenta con un script en el propio proyecto para la carga de las réplicas.

## Verificación
Para la verificación se ha consultado en el Docker la carga correcta de Consul y NGINX así como también la ejecución del proyecto que mandaba constantemente peticiones HTTP que se imprimían por consola.

## Repeticiones y Git

El historial contiene ramas `develop`, `develop2` y `develop3` con commits identificables del desarrollo.

## Vídeo explicativo
https://youtu.be/q8BYr6jGMMk
