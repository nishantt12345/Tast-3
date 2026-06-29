package chatboat;
public class ChatBot {

    ResponseEngine engine;

    public ChatBot() throws Exception{

        engine = new ResponseEngine();
    }

    public String reply(String userMessage){

        return engine.getResponse(userMessage);
    }
}