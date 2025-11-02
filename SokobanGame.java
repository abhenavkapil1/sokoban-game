//Name: Abhenav
//Date: January 10, 2023
//Purpose: To code my club penguin soccer themed sokoban game

//libraries
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.applet.Applet;
import java.io.FileInputStream.*;
import java.io.*;
import sun.audio.*;
import java.applet.AudioClip;
//start of the applet
public class SokobanGame extends Applet implements ActionListener
{
    AudioClip soundFile;
    Panel p_card;  //to hold all of the screens
    Panel card1, card2, card3, card4, card5;
    CardLayout cdLayout = new CardLayout ();

    //grid
    int row = 7;
    int col = 7;

    //where the player will start
    int x = 3;
    int y = 2;
    int level = 1;
    JLabel a[] = new JLabel [row * col];
    //base level grid
    //the arrays
    char ground[] [] = {{'w', 'w', 'w', 'w', 'w', 'w', 'w'},
	    {'w', 'n', 'n', 'g', 'n', 'n', 'w'},
	    {'w', 'n', 'n', 'n', 'n', 'n', 'w'},
	    {'w', 'n', 'n', 'n', 'n', 'g', 'w'},
	    {'w', 'g', 'n', 'n', 'n', 'n', 'w'},
	    {'w', 'n', 'n', 'n', 'g', 'n', 'w'},
	    {'w', 'w', 'w', 'w', 'w', 'w', 'w'}};

    char top[] [] = {{'w', 'w', 'w', 'w', 'w', 'w', 'w'},
	    {'w', 'n', 'n', 'n', 'n', 'n', 'w'},
	    {'w', 'n', 'n', 'b', 'n', 'n', 'w'},
	    {'w', 'n', 'n', 'n', 'b', 'n', 'w'},
	    {'w', 'n', 'b', 'n', 'b', 'n', 'w'},
	    {'w', 'n', 'n', 'n', 'n', 'n', 'w'},
	    {'w', 'w', 'w', 'w', 'w', 'w', 'w'}};
    //level 1 grid
    int x1 = 3;
    int y1 = 2;
    char ground1[] [] = {{'w', 'w', 'w', 'w', 'w', 'w', 'w'},
	    {'w', 'n', 'n', 'g', 'n', 'n', 'w'},
	    {'w', 'n', 'n', 'n', 'n', 'n', 'w'},
	    {'w', 'n', 'n', 'n', 'n', 'g', 'w'},
	    {'w', 'g', 'n', 'n', 'n', 'n', 'w'},
	    {'w', 'n', 'n', 'n', 'g', 'n', 'w'},
	    {'w', 'w', 'w', 'w', 'w', 'w', 'w'}};

    char top1[] [] = {{'w', 'w', 'w', 'w', 'w', 'w', 'w'},
	    {'w', 'n', 'n', 'n', 'n', 'n', 'w'},
	    {'w', 'n', 'n', 'b', 'n', 'n', 'w'},
	    {'w', 'n', 'n', 'n', 'b', 'n', 'w'},
	    {'w', 'n', 'b', 'n', 'b', 'n', 'w'},
	    {'w', 'n', 'n', 'n', 'n', 'n', 'w'},
	    {'w', 'w', 'w', 'w', 'w', 'w', 'w'}};
    //level 2 grid
    int x2 = 3;
    int y2 = 4;
    char ground2[] [] = {{'w', 'w', 'w', 'w', 'w', 'w', 'w'},
	    {'w', 'n', 'n', 'n', 'n', 'g', 'w'},
	    {'w', 'n', 'n', 'g', 'n', 'n', 'w'},
	    {'w', 'n', 'n', 'n', 'n', 'n', 'w'},
	    {'w', 'n', 'n', 'n', 'n', 'n', 'w'},
	    {'w', 'g', 'n', 'n', 'g', 'n', 'w'},
	    {'w', 'w', 'w', 'w', 'w', 'w', 'w'}};

    char top2[] [] = {{'w', 'w', 'w', 'w', 'w', 'w', 'w'},
	    {'w', 'n', 'n', 'n', 'n', 'n', 'w'},
	    {'w', 'n', 'b', 'n', 'n', 'b', 'w'},
	    {'w', 'n', 'n', 'n', 'n', 'n', 'w'},
	    {'w', 'n', 'n', 'n', 'b', 'n', 'w'},
	    {'w', 'n', 'b', 'n', 'n', 'n', 'w'},
	    {'w', 'w', 'w', 'w', 'w', 'w', 'w'}};
    //level 3 grid
    int x3 = 5;
    int y3 = 4;
    char ground3[] [] = {{'w', 'w', 'w', 'w', 'w', 'w', 'w'},
	    {'w', 'w', 'n', 'g', 'n', 'n', 'w'},
	    {'w', 'g', 'n', 'n', 'n', 'n', 'w'},
	    {'w', 'n', 'n', 'n', 'n', 'w', 'w'},
	    {'w', 'n', 'n', 'n', 'n', 'g', 'w'},
	    {'w', 'g', 'n', 'n', 'n', 'n', 'w'},
	    {'w', 'w', 'w', 'w', 'w', 'w', 'w'}};

    char top3[] [] = {{'w', 'w', 'w', 'w', 'w', 'w', 'w'},
	    {'w', 'w', 'n', 'n', 'n', 'n', 'w'},
	    {'w', 'n', 'n', 'n', 'b', 'n', 'w'},
	    {'w', 'n', 'b', 'n', 'n', 'w', 'w'},
	    {'w', 'n', 'n', 'n', 'b', 'n', 'w'},
	    {'w', 'n', 'b', 'n', 'n', 'n', 'w'},
	    {'w', 'w', 'w', 'w', 'w', 'w', 'w'}};
    //level 4 grid
    int x4 = 2;
    int y4 = 3;
    char ground4[] [] = {{'w', 'w', 'w', 'w', 'w', 'w', 'w'},
	    {'w', 'n', 'n', 'g', 'n', 'n', 'w'},
	    {'w', 'n', 'n', 'n', 'n', 'g', 'w'},
	    {'w', 'n', 'n', 'w', 'n', 'w', 'w'},
	    {'w', 'n', 'n', 'g', 'w', 'w', 'w'},
	    {'w', 'g', 'n', 'n', 'n', 'g', 'w'},
	    {'w', 'w', 'w', 'w', 'w', 'w', 'w'}};

    char top4[] [] = {{'w', 'w', 'w', 'w', 'w', 'w', 'w'},
	    {'w', 'n', 'b', 'n', 'n', 'n', 'w'},
	    {'w', 'n', 'n', 'n', 'b', 'n', 'w'},
	    {'w', 'b', 'n', 'w', 'n', 'w', 'w'},
	    {'w', 'n', 'b', 'n', 'w', 'w', 'w'},
	    {'w', 'n', 'n', 'n', 'b', 'n', 'w'},
	    {'w', 'w', 'w', 'w', 'w', 'w', 'w'}};
    //level 5 grid
    int x5 = 1;
    int y5 = 5;
    char ground5[] [] = {{'w', 'w', 'w', 'w', 'w', 'w', 'w'},
	    {'w', 'w', 'g', 'n', 'n', 'n', 'w'},
	    {'w', 'w', 'w', 'w', 'n', 'n', 'w'},
	    {'w', 'g', 'n', 'n', 'n', 'n', 'w'},
	    {'w', 'w', 'n', 'n', 'w', 'n', 'w'},
	    {'w', 'w', 'g', 'n', 'w', 'g', 'w'},
	    {'w', 'w', 'w', 'w', 'w', 'w', 'w'}};

    char top5[] [] = {{'w', 'w', 'w', 'w', 'w', 'w', 'w'},
	    {'w', 'w', 'n', 'b', 'n', 'n', 'w'},
	    {'w', 'w', 'w', 'w', 'n', 'b', 'w'},
	    {'w', 'n', 'b', 'n', 'n', 'n', 'w'},
	    {'w', 'w', 'b', 'n', 'w', 'n', 'w'},
	    {'w', 'w', 'n', 'n', 'w', 'n', 'w'},
	    {'w', 'w', 'w', 'w', 'w', 'w', 'w'}};

    //init method for the game
    public void init ()
    {   soundmusic ();
	p_card = new Panel ();
	p_card.setLayout (cdLayout);
	//calling screens
	soundmusic ();
	screen1 ();
	screen2 ();
	screen3 ();
	screen4 ();
	screen5 ();
	//screen layout and resizing
	resize (500, 550);
	setLayout (new BorderLayout ());
	add ("Center", p_card);
    }


    //Welcome screen for the game
    public void screen1 ()
    { //screen 1 is set up.
	card1 = new Panel ();
	card1.setBackground (new Color (190, 215, 225));
	JLabel title = new JLabel ("By Abhenav Kapil");
	title.setFont (new Font ("Broadway", Font.PLAIN, 20));
	title.setForeground (new Color (0, 162, 162));
	//the welcome screen image
	JButton picw = new JButton (createImageIcon ("welcomescreen.png"));
	picw.setActionCommand ("s2");
	picw.addActionListener (this);
	picw.setBorder (null);
	card1.add (title);
	card1.add (picw);
	p_card.add ("1", card1);
    }


    //Instructions screen
    public void screen2 ()
    { //screen 2 is set up.
	card2 = new Panel ();
	card2.setBackground (new Color (190, 215, 225));
	JButton pic2 = new JButton (createImageIcon ("Instructions400.png"));
	pic2.setActionCommand ("s3");
	pic2.addActionListener (this);
	pic2.setBorder (null);
	card2.add (pic2);
	p_card.add ("2", card2);
    }


    //The main game screen with the game grid
    public void screen3 ()
    { //screen 3 is set up.
	card3 = new Panel ();
	card3.setBackground (new Color (190, 215, 225));
	//title prompt
	JLabel title = new JLabel ("Sokoban Game");
	title.setForeground (Color.black);
	//next button
	JButton done = new JButton ("Done Levels");
	done.setActionCommand ("s4");
	done.addActionListener (this);
	done.setBackground (Color.white);
	done.setForeground (new Color (132, 179, 151));
	//nextlevel button
	JButton nextLevel = new JButton ("Next Level");
	nextLevel.setActionCommand ("nextLevel");
	nextLevel.addActionListener (this);
	nextLevel.setBackground (new Color (0, 162, 162));
	nextLevel.setForeground (Color.white);
	//reset button
	JButton reset = new JButton ("Reset");
	reset.setActionCommand ("Reset");
	reset.addActionListener (this);
	reset.setBackground (new Color (0, 162, 162));
	reset.setForeground (Color.white);


	//Set up grid
	Panel p = new Panel (new GridLayout (row, col));
	int move = 0;
	for (int i = 0 ; i < row ; i++)
	{
	    for (int j = 0 ; j < col ; j++)
	    {
		a [move] = new JLabel (createImageIcon (ground [i] [j] + "" + top [i] [j] + ".png"));
		//change to be your size
		a [move].setPreferredSize (new Dimension (64, 64));
		p.add (a [move]);
		move++;
	    }
	}


	a [x * col + y].setIcon (createImageIcon (ground [x] [y] + "down.png"));

	//code for the buttons that make the player move
	//going up
	JButton up = new JButton ("Up");
	up.setActionCommand ("up");
	up.addActionListener (this);
	up.setBackground (new Color (0, 162, 162));
	up.setForeground (Color.white);
	//going down
	JButton down = new JButton ("Down");
	down.setActionCommand ("down");
	down.addActionListener (this);
	down.setBackground (new Color (0, 162, 162));
	down.setForeground (Color.white);
	//going right
	JButton right = new JButton ("Right");
	right.setActionCommand ("right");
	right.addActionListener (this);
	right.setBackground (new Color (0, 162, 162));
	right.setForeground (Color.white);
	//going left
	JButton left = new JButton ("Left");
	left.setActionCommand ("left");
	left.addActionListener (this);
	left.setBackground (new Color (0, 162, 162));
	left.setForeground (Color.white);

	//declaring all the widgets
	card3.add (title);
	card3.add (done);
	card3.add (nextLevel);
	card3.add (reset);
	card3.add (p);

	Panel dir = new Panel (new GridLayout (2, 3));
	JLabel filler = new JLabel ("");
	JLabel filler2 = new JLabel ("");
	dir.add (filler);
	dir.add (up);
	dir.add (filler2);
	//more declaring
	dir.add (left);
	dir.add (down);
	dir.add (right);
	card3.add (dir);

	p_card.add ("3", card3);
    }


    //The win screen when the user completes all levels
    public void screen4 ()
    { //screen 4 is set up.
	card4 = new Panel ();
	card4.setBackground (new Color (190, 215, 225));
	//screen title
	JLabel title = new JLabel ("GREAT JOB!");
	title.setFont (new Font ("Broadway", Font.PLAIN, 20));
	//button to next screen
	JButton next = new JButton ("Conclusion");
	next.setActionCommand ("s5");
	next.addActionListener (this);
	next.setBackground (new Color (0, 162, 162));
	next.setForeground (Color.white);
	//win screen picture
	JLabel win = new JLabel (createImageIcon ("winscreen.png"));
	//declaring
	card4.add (win);
	card4.add (title);
	card4.add (next);
	p_card.add ("4", card4);
    }


    //The last screen which has the conclusion
    public void screen5 ()
    { //screen 5 is set up.
	card5 = new Panel ();
	card5.setBackground (new Color (190, 215, 225));
	JLabel title = new JLabel ("You've reached the end!");
	title.setFont (new Font ("Broadway", Font.PLAIN, 20));
	//button to re-play game
	JButton next = new JButton ("Play again?");
	next.setActionCommand ("s1");
	next.addActionListener (this);
	next.setBackground (new Color (0, 162, 162));
	next.setForeground (Color.white);
	//button to end the game
	JButton end = new JButton ("Quit?");
	end.setActionCommand ("s6");
	end.addActionListener (this);
	end.setBackground (new Color (0, 162, 162));
	end.setForeground (Color.white);
	//end screen picture
	JLabel pic = new JLabel (createImageIcon ("conclusion.png"));

	//declaring
	card5.add (pic);
	card5.add (title);
	card5.add (next);
	card5.add (end);
	p_card.add ("5", card5);
    }


    protected static ImageIcon createImageIcon (String path)
    { //needed for inserting images in the applet
	java.net.URL imgURL = SokobanGame.class.getResource (path);
	if (imgURL != null)
	{
	    return new ImageIcon (imgURL);
	}


	else
	{
	    System.err.println ("Couldn't find file: " + path);
	    return null;
	}
    }

//code to add background music
    public void sound ()
    {
	AudioClip soundFile;
	    soundFile = getAudioClip (getCodeBase(), "newsongsk.au");
	    //this attaches the sound file "newsongsk"
	    soundFile.loop ();
	    //put the sound on repeat

	}

    //Code to redraw the grid
    public void redraw ()
    {
	int move = 0;
	//for loop
	for (int i = 0 ; i < row ; i++)
	{
	    for (int j = 0 ; j < col ; j++)
	    {
		a [move].setIcon (createImageIcon (ground [i] [j] + "" + top [i] [j] + ".png"));
		move++;
	    }
	}
    }


    //Code to determine if user wins
    public boolean win ()
    {
	for (int i = 0 ; i < row ; i++)
	{
	    for (int j = 0 ; j < col ; j++)
	    {
		if (ground [i] [j] == 'g' && top [i] [j] != 'b')
		    return false;
	    }
	} //if opposite of what loop is looking for


	return true;
    }


    //Code to advance onto the next level
    public void nextlevel ()
    { //moving onto level 2
	level++;
	if (level == 2)
	{
	    copyOver (ground, ground2);
	    copyOver (top, top2);
	    x = x2;
	    y = y2;

	} //moving onto level 3


	else if (level == 3)
	{
	    copyOver (ground, ground3);
	    copyOver (top, top3);
	    x = x3;
	    y = y3;
	} //moving onto level 4


	else if (level == 4)
	{
	    copyOver (ground, ground4);
	    copyOver (top, top4);
	    x = x4;
	    y = y4;
	}


	//moving onto level 5
	else if (level == 5)
	{
	    copyOver (ground, ground5);
	    copyOver (top, top5);
	    x = x5;
	    y = y5;
	}


	else
	{ //going back to base level
	    copyOver (ground, ground1);
	    copyOver (top, top1);
	    x = x1;
	    y = y1;

	} //redrawing


	redraw ();
	a [x * col + y].setIcon (createImageIcon (ground [x] [y] + "down.png"));

    }


    //Code to reset each level
    public void reset ()
    { //reset 1
	if (level == 1)
	{
	    copyOver (ground, ground1);
	    copyOver (top, top1);
	    x = x1;
	    y = y1;
	} //reset 2


	else if (level == 2)
	{
	    copyOver (ground, ground2);
	    copyOver (top, top2);
	    x = x2;
	    y = y2;
	} //reset 3


	else if (level == 3)
	{
	    copyOver (ground, ground3);
	    copyOver (top, top3);
	    x = x3;
	    y = y3;
	} //reset 4


	else if (level == 4)
	{
	    copyOver (ground, ground4);
	    copyOver (top, top4);
	    x = x4;
	    y = y4;
	} //reset 5


	else if (level == 5)
	{
	    copyOver (ground, ground5);
	    copyOver (top, top5);
	    x = x5;
	    y = y5;
	}

	//redrawing screen
	redraw ();
	a [x * col + y].setIcon (createImageIcon (ground [x] [y] + "down.png"));
    }


    //code for movoing character up
    public void moveUp ()
    { //wall
	if (top [x - 1] [y] == 'w')
	    showStatus ("That's a wall. Can't go there!");
	//either goal or nothing
	else if (top [x - 1] [y] == 'n')
	{
	    x--;
	    showStatus ("Moving up");
	}


	//box
	else if (top [x - 1] [y] == 'b')
	{
	    if (x - 2 >= 0 && top [x - 2] [y] == 'n')

		top [x - 2] [y] = 'b';
	    top [x - 1] [y] = 'n';
	    x--;
	    showStatus ("Kicking the ball!");
	}


	else
	    showStatus ("Ball can't move there");

	//update screen
	redraw ();
	a [x * col + y].setIcon (createImageIcon (ground [x] [y] + "up.png"));
    }


    //code for moving down
    public void moveDown ()
    { //wall
	if (top [x + 1] [y] == 'w')
	    showStatus ("That's a wall. Can't go there!");
	//either goal or nothing
	else if (top [x + 1] [y] == 'n')
	{
	    x++;
	    showStatus ("Moving down");
	}


	//box
	else if (top [x + 1] [y] == 'b')
	{
	    if (x + 2 >= 0 && top [x + 2] [y] == 'n')

		top [x + 2] [y] = 'b';
	    top [x + 1] [y] = 'n';
	    x++;
	    showStatus ("Kicking the ball!");
	}


	else
	    showStatus ("Ball can't move there");

	//update screen
	redraw ();
	a [x * col + y].setIcon (createImageIcon (ground [x] [y] + "down.png"));

    }


    //code for moving left
    public void moveLeft ()
    { //wall
	if (top [x] [y - 1] == 'w')
	    showStatus ("That's a wall. Can't go there!");
	//either goal or nothing
	else if (top [x] [y - 1] == 'n')
	{
	    y--;
	    showStatus ("Moving left");
	}


	//box
	else if (top [x] [y - 1] == 'b')
	{
	    if (y - 2 >= 0 && top [x] [y - 2] == 'n')

		top [x] [y - 2] = 'b';
	    top [x] [y - 1] = 'n';
	    y--;
	    showStatus ("Kicking the ball!");
	}


	else
	    showStatus ("Ball can't move there");

	//update screen
	redraw ();
	a [x * col + y].setIcon (createImageIcon (ground [x] [y] + "left.png"));
    }


    //code for moving right
    public void moveRight ()
    { //wall
	if (top [x] [y + 1] == 'w')
	    showStatus ("That's a wall. Can't go there!");
	//either goal or nothing
	else if (top [x] [y + 1] == 'n')
	{
	    y++;
	    showStatus ("Moving right");
	}


	//box
	else if (top [x] [y + 1] == 'b')
	{
	    if (y + 2 >= 0 && top [x] [y + 2] == 'n')

		top [x] [y + 2] = 'b';
	    top [x] [y + 1] = 'n';
	    y++;
	    showStatus ("Kicking the ball!");
	}


	else
	    showStatus ("Ball can't move there");

	//update screen
	redraw ();
	a [x * col + y].setIcon (createImageIcon (ground [x] [y] + "right.png"));
    }


    public void soundmusic ()
    {

	soundFile = getAudioClip (getCodeBase (), "newsongsk.wav");
	//this attaches the sound file "newsongsk"
	soundFile.loop ();
	//put the sound on repeat

    }

    //Code to CopyOver - move code over
    public void copyOver (char a[] [], char b[] [])
    { //for loop
	for (int i = 0 ; i < row ; i++)
	{
	    for (int j = 0 ; j < col ; j++)
	    {
		a [i] [j] = b [i] [j];
	    }
	}
    }

    public void actionPerformed (ActionEvent e)
    { //moves between the screens
	if (e.getActionCommand ().equals ("s1"))
	    cdLayout.show (p_card, "1");
	else if (e.getActionCommand ().equals ("s2"))
	    cdLayout.show (p_card, "2");
	else if (e.getActionCommand ().equals ("s3"))
	    cdLayout.show (p_card, "3");
	else if (e.getActionCommand ().equals ("s4"))
	    cdLayout.show (p_card, "4");
	else if (e.getActionCommand ().equals ("s5"))
	    cdLayout.show (p_card, "5");
	else if (e.getActionCommand ().equals ("s6"))
	    System.exit (0);
	//moving with game control buttons
	else if (e.getActionCommand ().equals ("s1"))
	    soundmusic ();
	else if (e.getActionCommand ().equals ("up"))
	    moveUp ();
	else if (e.getActionCommand ().equals ("down"))
	    moveDown ();
	else if (e.getActionCommand ().equals ("left"))
	    moveLeft ();
	else if (e.getActionCommand ().equals ("right"))
	    moveRight ();
	//nextlevel button
	else if (e.getActionCommand ().equals ("nextLevel"))
	    nextlevel ();
	//reset button
	else if (e.getActionCommand ().equals ("Reset"))
	    reset ();

	//win factor and win message
	if (win ())
	    JOptionPane.showMessageDialog (null, "Nice work completing this level", "You win!", JOptionPane.INFORMATION_MESSAGE);
    }
}
