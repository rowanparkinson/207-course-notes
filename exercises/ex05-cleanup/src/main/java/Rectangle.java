/** Represents a rectangle with a height and width.
 * Allows for area calculation, scaling, and area comparison with other rectangles.
 *
 */
public class Rectangle {
  private double width;
  private double height;

  /** Construct a new rectangle.
   *
   * @param w the width of the rectangle
   * @param h the height of the rectangle
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /** Calculates the area of this rectangle.
   *
   * @return a double representing the rectangle's area
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the Rectangle by a given factor.
   *
   * @param factor the number by which to scale the Rectangle
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /** Determines if this rectangle is larger than another rectangle.
   *
   * @param other the Rectangle to compare against
   * @return true if this rectangle is larger than other
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
