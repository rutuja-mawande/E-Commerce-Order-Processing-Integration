import com.sap.gateway.ip.core.customdev.util.Message
import groovy.json.JsonSlurper
import java.io.Reader

def Message processData(Message message) {

    Reader reader = message.getBody(java.io.Reader)

    def json = new JsonSlurper().parse(reader)

    message.setProperty("productTitle", json.title)
    message.setProperty("productPrice", json.price)

    return message
}
