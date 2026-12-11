# Versiones

## v4.0.1 [Cambio de figura a rombo]
Se realizo el cambio de cuadrado a rombo con un cambio en la logica original de `Rectangle` y `fillRect` a la de un rombo mediante `Polygon` y `fiilPolygon` en la clase `Ventana`. Para no hacer muchas repeticiones  se creo el metodo `crearRombo` donde hacemos los calculos para hacer el dibujo del rombo. 

## v4.0.2 [Pusar y renudar al dar clic]
Se agrego la funcion de pausar por completo el proceso al dar clic y que vuelva a moverse cuando le demos clic de nuevo. En `Corredor` se agrego una variable booleana pausado y ademas de los metodos `estadoPausado` y `cambioEstado`. En `Pista` se añadio el metodo `pausar` tambien se agrego a la logica original el `wait()` y `notifyAll()`. Ademas en `Ventana` se uso mousePressed ya que fue mas efectivo que mouseClicked para este caso ya que los rombos esta en movimiento.

## v4.0.3 [Boton para eliminar un proceso aletorio]
Se agrego el boton de eliminar que nos ayuda a eliminar un proceso, puede eliminar ya sea un proceso inicial o una copia que se haya hecho. Esto gracias a que en `Pista` se agrego el metodo `eliminarAletorio`, la cual selecciona cual eliminar mediante el `ThreadLocalRandom` y interrumpe el proceso mediante `interrupt` y notifica a los demas hilos.
