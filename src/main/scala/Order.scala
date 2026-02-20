package fixtures.models

enum OrderStatus:
  case Pending, Confirmed, Shipped, Delivered, Cancelled

case class OrderItem(productId: String, quantity: Int, price: Double):
  def subtotal: Double = price * quantity

case class Order(id: String, items: scala.collection.mutable.ListBuffer[OrderItem]):
  var status: OrderStatus = OrderStatus.Pending
  def addItem(item: OrderItem): Unit = items += item
  def calculateTotal: Double = items.map(_.subtotal).sum
