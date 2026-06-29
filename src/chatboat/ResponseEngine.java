package chatboat;
public class ResponseEngine {

    FAQDatabase db;
    NLPProcessor nlp;

    public ResponseEngine() throws Exception{

        db = new FAQDatabase();
        nlp = new NLPProcessor();
    }

    public String getResponse(String message){

        message = nlp.preprocess(message);

        String ans = db.getAnswer(message);

        if(ans != null)
            return ans;

        return "Sorry, I don't understand your question.";
    }
}
