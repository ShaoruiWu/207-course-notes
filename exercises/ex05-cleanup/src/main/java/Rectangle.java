/**
 * A rectangle with a width and a height.
 */
public class Rectangle {

  private double width;
  private double height;

  /**
   * Creates a rectangle with the given width and height.
   *
   * @param width  the width of the rectangle
   * @param height the height of the rectangle
   */
  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  /**
   * Returns the area of this rectangle.
   *
   * @return the area, computed as width times height
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales this rectangle by the given factor.
   *
   * @param factor the factor to scale by
   */
  public void scale(double factor) {
    width *= factor;
    height *= factor;
  }

  /**
   * Returns whether this rectangle is larger than the other rectangle.
   *
   * @param other the rectangle to compare with
   * @return true iff this rectangle's area is greater
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}