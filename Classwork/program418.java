class Student
{
    public int RNo;
    public String Name;
    public float Marks;
    public String City;

    @Override
    public String toString()
    {
        return RNo +" | "+Name+" | "+Marks+" | "+City;
    }

}

class program418
{
    public static void main(String A[])
    {
        Student sobj = new Student();
        sobj.RNo = 11;
        sobj.Name = "Amit";
        sobj.Marks = 89.78f;
        sobj.City = "pune";

        System.out.println(sobj);    //Implicit Call to toString
    }

}