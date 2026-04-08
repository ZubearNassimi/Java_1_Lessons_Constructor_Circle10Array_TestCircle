package Lessons.Constructor.Circle10Array;

public class TestCircle
{
    public static void main(String[]args)
    {
        Circle[] circleArray = new Circle[10];

        for(int i=0; i<circleArray.length; i++) //Printing Circle array
            System.out.println (circleArray[i]);
    }
}
//Default value of Circle array is null