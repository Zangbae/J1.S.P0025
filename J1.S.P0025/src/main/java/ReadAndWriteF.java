import java.io.*;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ReadAndWriteF
{

    public static void main(String[] args) {
        StringBuffer format = new StringBuffer();
        try(BufferedReader br = new BufferedReader(new FileReader("FileRead.txt"))){
            String line;

            while((line = br.readLine()) != null){
                if(line.isEmpty()){
                    continue;
                }
                format.append(chuanhoa(line)).append("\n");
            }
            System.out.println("đọc file thành công");
        }catch(IOException e){
            System.out.println("Lỗi khi đọc file: "+e.getMessage());
        }
        //đọc file

        try(BufferedWriter bw = new BufferedWriter(new FileWriter("FileWrite.txt"))){
            bw.write(format.toString());
            System.out.println("nhập vào file thành công");
        }catch(IOException e){
            System.out.println("lỗi khi ghi file: "+e.getMessage());
        }
        //viết vào file

        try(BufferedReader dl = new BufferedReader(new FileReader("FileWrite.txt"))){
            String line;
            while((line = dl.readLine()) != null){
                System.out.println("" +line);
            }
        }catch(IOException e){
            System.out.println("lỗi khi đọc file: "+e.getMessage());
        }
        //xuất ra file đã sửa
    }


    public static String chuanhoa(String s){

        s = s.trim().replaceAll("\\s+"," ");
        s = s.replaceAll("([,.:])\\s+", "$1 ");
        Pattern pattern = Pattern.compile("[.]\\s*([a-z])");
        Matcher matcher = pattern.matcher(s);
        s = matcher.replaceAll(match ->". "+match.group(1).toUpperCase());
        s = s.replaceAll("\\s+([.,])","$1");
        s = s.replaceAll("\"\\s*(.*?)\\s*\"", "\"$1\"");
        s = s.substring(0,1).toUpperCase() + s.substring(1);

        return s;
    }
}
