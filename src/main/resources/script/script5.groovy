
import com.sap.gateway.ip.core.customdev.util.Message
import groovy.json.JsonSlurper
import java.io.Reader

def Message processData(Message message) {

    Reader reader = message.getBody(java.io.Reader)

    def json = new JsonSlurper().parse(reader)

    def price = json.price
    def quantity = message.getProperty("quantity").toInteger()

    def total = price * quantity

    message.setProperty("price", price)
    message.setProperty("title", json.title)
    message.setProperty("totalAmount", total)

    return message
}