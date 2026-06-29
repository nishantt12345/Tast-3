package chatboat;
public class NLPProcessor {

    public String preprocess(String input){

        input = input.toLowerCase();

        input = input.replaceAll("[^a-zA-Z ]", "");

        input = input.trim();

        return input;
    }
}