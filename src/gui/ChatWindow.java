package gui;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import chatboat.ChatBot;
public class ChatWindow extends JFrame {

    JTextArea area;

    JTextField input;

    ChatBot bot;

    public ChatWindow() throws Exception{

        bot = new ChatBot();

        setTitle("AI Chatbot");

        setSize(500,500);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        area = new JTextArea();

        area.setEditable(false);

        input = new JTextField();

        add(new JScrollPane(area), BorderLayout.CENTER);

        add(input, BorderLayout.SOUTH);

        input.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent e){

                String msg = input.getText();

                area.append("You : "+msg+"\n");

                area.append("Bot : "+bot.reply(msg)+"\n\n");

                input.setText("");
            }

        });

        setVisible(true);
    }
}