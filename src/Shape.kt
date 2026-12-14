
abstract class Shape(var color: String) {
    abstract fun getArea(): Double
    override fun toString(): String {
        return "Shape(color=$color)"
    }
}

class Rectngle(
    var length: Int,
    var width: Int, color: String
) : Shape(color) {

    override fun getArea(): Double {
        val area = length * width
        return area.toDouble()
    }

    override fun toString(): String {
        return "Rectangle(length=$length, width=$width, color=$color)"
    }
}

class Tringle(
    var base: Int,
    var height: Int, color: String
) : Shape(color) {
    override fun getArea(): Double {
        val area = 0.5 * base * height
        return area
    }

    override fun toString(): String {
        return "Triangle(base=$base, height=$height, color=$color)"
    }

}
