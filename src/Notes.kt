fun main() {
    val myInt: Int = 3
    val myByte: Byte = 0
    val myShort: Short = 3
    val myLong = 3L


    val myFloat = 0.0F
//default decimal type
    val myDouble: Double = 0.0

// unsigned number types
    val myUnsignedInt: UInt = 0u

    val myChar = 'a'
    val myString: String = "Hello World"

    val myBoolean = true

    if (myInt > 3) {
        println("It's not greater than 3 😊")
    }else{
        println("It's greater than 3 ☹")
    }

    val g = 9.8 //gravity acc in m/s^2


    val myCircle = Circle(radius = 1.0, x = 2.0, y = 3.0)
    val myCircle2 = Circle(radius = 2.0, x = 3.0, y = 2.0)
    val myCircle3 = Circle(x = 2.0, y = 2.0)
    val myCircle4 = Circle(x = 3.5, radius = 2.4)

}




class Circle(
    val radius: Double = 1.0,
    val x: Double = 0.0,
    val y: Double = 0.0) {


}