package chatboat;
import java.io.*;
import java.util.*;

public class FAQDatabase {

    private Map<String, String> faq = new HashMap<>();

    public FAQDatabase() throws Exception {

        BufferedReader br = new BufferedReader(new FileReader("faq.txt"));

        String line;

        while((line = br.readLine()) != null){

            String[] data = line.split("=");

            faq.put(data[0].toLowerCase(), data[1]);
        }

        br.close();
    }

    public String getAnswer(String question){

        return faq.get(question.toLowerCase());
    }

    public Set<String> getQuestions(){

        return faq.keySet();
    }
}