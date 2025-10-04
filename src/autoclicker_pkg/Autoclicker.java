package autoclicker_pkg;

import javax.swing.*;

import java.awt.FlowLayout;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.awt.AWTException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


//This is a java program that allows the user to define
//3 keys to autoclick and the delay between each click

public class Autoclicker extends JFrame {
	
	//Fields for the key and the delay
	private JTextField[] keyFields = new JTextField[3];
	private JTextField[] delayFields = new JTextField[3];
	
	//Control variables
	private volatile boolean autoclickAttivo = false;
	
	//-----Instantiation of the Autoclicker class for the UI 
    public Autoclicker() {
        super("Autoclicker Java");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 200);
        setLayout(new FlowLayout());
        
        //-----UI for adding keys to press and the delay
        for (int i = 0; i < 3; i++) {
        	//Key
        	add(new JLabel("Tasto " + (i + 1) + ":"));
        	keyFields[i] = new JTextField(5);
        	add(keyFields[i]);
        	
        	//delay
        	add(new JLabel("Delay (ms):"));
        	delayFields[i] = new JTextField(5);
        	add(delayFields[i]);
        }
        
        
        //-----UI Buttons
        JButton startButton = new JButton("Avvia");
        JButton stopButton = new JButton("Ferma");
        
        add(startButton);
        add(stopButton);
        
        //-----Buttons logic
        startButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		autoclickAttivo = true;
        		startAutoclick();
        	}
        });
        
        stopButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		autoclickAttivo = false;
        	}
        });
        
        
        //Confirms visibility
        setVisible(true);
    }
    
    private void startAutoclick() {
    	for (int i = 0; i < 3; i++) {
    		String keyText = keyFields[i].getText().trim();
    		String delayText = delayFields[i].getText().trim();
    		
    		if(!keyText.isEmpty() && !delayText.isEmpty()) {
    			try {
    				int keyCode = KeyEvent.getExtendedKeyCodeForChar(keyText.charAt(0));
    				int delay = Integer.parseInt(delayText);
    				new Thread(() -> {
    					try {
    						Robot robot = new Robot();
    						while(autoclickAttivo) {
    							robot.keyPress(keyCode);
    							robot.keyRelease(keyCode);
    							Thread.sleep(delay);
    						}
    					} catch (AWTException | InterruptedException ex) {
    						ex.printStackTrace();
    					}
    				}).start();
    			} catch (NumberFormatException e) {
    				JOptionPane.showMessageDialog(this,
    						"Il delay deve essre un numero per il tasto " + (i + 1),
    						"Errore",
    						JOptionPane.ERROR_MESSAGE);
    			}
    		}
    	}
    }

    public static void main(String[] args) {
        new Autoclicker();
    }
}


//2132112312131213211231213