import java.beans.Transient;
import org.junit.*;
public class addTest{
    @Test
    public void test1forAdd(){
        add add_var=new add();
        Assert.assertEquals(7,add_var.addNumbers(4, 3));
         Assert.assertEquals(9,add_var.addNumbers(4, 5));
          Assert.assertEquals(7,add_var.addNumbers(4, 3));
    }

}