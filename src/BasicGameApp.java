//Basic Game Application
// Basic Object, Image, Movement
// Threaded

//*******************************************************************************
//Import Section
//Add Java libraries needed for the game
//import java.awt.Canvas;

//Graphics Libraries
import java.awt.Graphics2D;
import java.awt.image.BufferStrategy;
import java.awt.*;
import javax.swing.JFrame;
import javax.swing.JPanel;

//*******************************************************************************

public class BasicGameApp implements Runnable {

    //Variable Definition Section
    //Declare the variables used in the program
    //You can set their initial values too

    //Sets the width and height of the program window
    final int WIDTH = 1000;
    final int HEIGHT = 700;

    //Declare the variables needed for the graphics
    public JFrame frame;
    public Canvas canvas;
    public JPanel panel;

    public BufferStrategy bufferStrategy;

    Wesley Wesley;
    Sam Sam;
    Truck Truck;
    Truck Truck2;
    Luffy Luffy;
    Image WesleyImage;
    Image SamImage;
    Image TruckImage;
    Image TruckImage2;
    Image LuffyImage;
    Image Chenbo = Toolkit.getDefaultToolkit().getImage("Chenbo.png");
    Truck[] TruckShower;

    public boolean firstWesleyTruckCrash = true;
    public boolean firstWesleySamCrash = true;
    public boolean firstSamTruckCrash = true;
    public int x;

    // Main method definition
    // This is the code that runs first and automatically
    public static void main(String[] args) {
        BasicGameApp ex = new BasicGameApp();   //creates a new instance of the game
        new Thread(ex).start();//creates a threads & starts up the code in the run( ) method
    }


    // This section is the setup portion of the program
    // Initialize your variables and construct your program objects here.
    public BasicGameApp() { // BasicGameApp constructor

        setUpGraphics();

        Wesley = new Wesley("Wesley.png", 300, 300,50);
        WesleyImage = Toolkit.getDefaultToolkit().getImage("Wesley.png");

        TruckImage = Toolkit.getDefaultToolkit().getImage("Truck.png");
        TruckShower = new Truck[6];
        for(int x = 0;x<TruckShower.length;x++){
            TruckShower[x] = new Truck("Truck"+1,(int) (Math.random()*WIDTH),(int) (Math.random()*HEIGHT), 50);
        }

        Sam = new Sam("Sam",163,428, 50);
        SamImage = Toolkit.getDefaultToolkit().getImage("Sam.png");
        run();
    } // end BasicGameApp constructor


//*******************************************************************************
//User Method Section
// put your code to do things here.

    // main thread
    // this is the code that plays the game after you set things up
    public void run() {
        //for the moment we will loop things forever.
        while (true) {
            moveThings();  //move all the game objects
            //if (Chenbo.isAlive == false){

           // }
            render();  // paint the graphics
            pause(30); // sleep for 10 ms
        }
    }

    public void moveThings() {
        Wesley.bounce();
        Truck.wrap();
        Sam.bounce();
        WesleyTruckCrash();
        SamTruckCrash();
        WesleySamCrash();

        for(int x = 0;x<TruckShower.length;x++){
            TruckShower[x].move();
        }
    }

    public void WesleyTruckCrash(){
        if(Wesley.rect.intersects(Truck.rect) && firstWesleyTruckCrash == true){
            firstWesleyTruckCrash = false;
            Wesley.dx = -Wesley.dx;
            Wesley.dy = -Wesley.dy;
            Truck.dx = -Truck.dx;
            Truck.dy = -Truck.dy;
        }
        if(Wesley.rect.intersects(Truck.rect)){
            firstWesleyTruckCrash = true;
        }
            render();
    }
    public void WesleySamCrash(){
        if(Wesley.rect.intersects(Sam.rect) && firstWesleySamCrash == true){
            firstWesleySamCrash = false;
            Wesley.dx = -Wesley.dx;
            Wesley.dy = -Wesley.dy;
            Sam.dx = -Sam.dx;
            Sam.dy = -Sam.dy;
        }
        if(Wesley.rect.intersects(Truck.rect)){
            firstWesleySamCrash = true;
        }
        render();
    }
    public void SamTruckCrash(){
        if(Sam.rect.intersects(Truck.rect) && firstSamTruckCrash == true){
            firstSamTruckCrash = false;
            Sam.dx = -Sam.dx;
            Sam.dy = -Sam.dy;
            Truck.dx = -Truck.dx;
            Truck.dy = -Truck.dy;
        }
        if(Wesley.rect.intersects(Truck.rect)){
            firstSamTruckCrash = true;
        }
        render();
    }
    //public void numCrash(){
    //    System.out.println("They crashed "+x+" times.");
    //}

    //Paints things on the screen using bufferStrategy
    private void render() {
        Graphics2D g = (Graphics2D) bufferStrategy.getDrawGraphics();
        g.clearRect(0, 0, WIDTH, HEIGHT);
        g.setColor(new Color(100, 200, 200));
        g.fillRect(800, 100, Wesley.health, 15);
        //draw the image
        g.drawImage(Chenbo, 0, 0, WIDTH, HEIGHT, null);
        g.drawImage(WesleyImage, Wesley.xpos, Wesley.ypos, Wesley.width, Wesley.height, null);
        g.drawImage(TruckImage, Truck.xpos, Truck.ypos, Truck.width, Truck.height, null);
        g.drawImage(SamImage, Sam.xpos, Sam.ypos, Sam.width, Sam.height, null);

        for (int x = 0; x < TruckShower.length; x++) {
            g.drawImage(TruckImage, TruckShower[x].xpos, TruckShower[x].ypos, TruckShower[x].width, TruckShower[x].height, null);
        }

        g.dispose();
        bufferStrategy.show();
    }

    //Pauses or sleeps the computer for the amount specified in milliseconds
    public void pause(int time ) {
        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {
        }
    }

    //Graphics setup method
    private void setUpGraphics() {
        frame = new JFrame("Application Template");   //Create the program window or frame.  Names it.

        panel = (JPanel) frame.getContentPane();  //sets up a JPanel which is what goes in the frame
        panel.setPreferredSize(new Dimension(WIDTH, HEIGHT));  //sizes the JPanel
        panel.setLayout(null);   //set the layout

        // creates a canvas which is a blank rectangular area of the screen onto which the application can draw
        // and trap input events (Mouse and Keyboard events)
        canvas = new Canvas();
        canvas.setBounds(0, 0, WIDTH, HEIGHT);
        canvas.setIgnoreRepaint(true);

        panel.add(canvas);  // adds the canvas to the panel.

        // frame operations
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //makes the frame close and exit nicely
        frame.pack();  //adjusts the frame and its contents so the sizes are at their default or larger
        frame.setResizable(false);   //makes it so the frame cannot be resized
        frame.setVisible(true);      //IMPORTANT!!!  if the frame is not set to visible it will not appear on the screen!

        // sets up things so the screen displays images nicely.
        canvas.createBufferStrategy(2);
        bufferStrategy = canvas.getBufferStrategy();
        canvas.requestFocus();
        System.out.println("DONE graphic setup");
    }

}
