
import com.sap.gateway.ip.core.customdev.util.Message

def Message processData(Message message) {

    def orderId = message.getProperty("orderId")
    def customerName = message.getProperty("customerName")
    def title = message.getProperty("title")
    def price = message.getProperty("price")
    def quantity = message.getProperty("quantity")
    def totalAmount = message.getProperty("totalAmount")

    def response = """
{
  "orderId":"${orderId}",
  "customerName":"${customerName}",
  "productName":"${title}",
  "quantity":"${quantity}",
  "price":"${price}",
  "totalAmount":"${totalAmount}",
  "status":"SUCCESS"
}
"""

    message.setBody(response)

    return message
}