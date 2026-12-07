import com.sap.gateway.ip.core.customdev.util.Message

def Message processData(Message message) {

    def errorResponse = """
{
   "status":"FAILED",
   "message":"Invalid Order Request"
}
"""

    message.setBody(errorResponse)

    return message
}