import kotlin.math.sqrt

open class GeometricObject(var color: String = "white", var filled: Boolean = false) {
    override fun toString(): String {
        return "{color:" + color + "}"
    }
}


class Triangle(var side1: Double = 1.0, var side2: Double = 1.0, var side3: Double = 1.0) : GeometricObject() {
    fun getArea(): Double {
        val s = getPerimeter() / 2
        val area = sqrt(s * (s - side1) * (s - side2) * (s - side3))
        return area
    }

    fun getPerimeter(): Double {
        return side1 +  side2 + side3
    }

    override fun toString(): String {
        return "Triangle: side1 = $side1, side2 = $side2, side3 = $side3"
    }

}

class Rectangle(
    var height: Double = 1.0,
    var width: Double = 1.0,
    color: String = "white",
    filled: Boolean = false
) : GeometricObject(color, filled) {
    fun getArea(): Double {
        val area = width * height
        return area
    }

    fun getPerimeter(): Double {
        return 2.0 * (width + height)
    }

    override fun toString(): String {
        return "Rectangle: height = $height, width = $width"
    }

}