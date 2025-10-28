import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

public class File {

    public static void saveEmployeeSpecialFormat(List<Employee> employees) {

         FileOutputStream fos = null;

         try {
             fos = new FileOutputStream("empleados.txt");

             //USAR BUFFER
             BufferedOutputStream bos = new BufferedOutputStream(fos);

             for (Employee employee : employees) {

                 String em = employee.toString() + "\n";
                 bos.write(em.getBytes());

             }

             bos.close();


         } catch (Exception e) {
             e.printStackTrace();
         }

    }

}
