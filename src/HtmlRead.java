import java.net.*;
import java.io.*;

public class HtmlRead {
    public String linkfirst;
    //public String linklast;

    public static void main(String[] args) {
        HtmlRead app = new HtmlRead("https://en.wikipedia.org/wiki/Shaquille_O%27Neal");
    }
    public HtmlRead(String first){
        linkfirst = first;
        //linklast = last;
        try{

            System.out.println();
            URL fred = new URL(linkfirst); //paste URL
            URLConnection urlc = fred.openConnection();
            urlc.setRequestProperty("User-Agent", "Mozilla 5.0 (Windows; U; " + "Windows NT 5.1; en-US; rv:1.8.0.11) ");
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(urlc.getInputStream()));
            String line;
            //String[] links;
            while ((line = reader.readLine()) != null) { //reads each line
                    while (line.contains("href=\"")) {  //keep running while line contains "href" (and not "hreflang")
                        if (line.contains("href=\"")) {
                            String start = line.substring(line.indexOf("href=\"") + 6); //deletes href to go to start of link
                            if (!start.substring(0,1).contains("#") && !start.substring(0,2).contains("mw") && !start.substring(0,3).contains("/w/") && !start.substring(0,8).contains("/static/") && !start.substring(0,5).contains("auth.")) {
                                    String link = start.substring(0, start.indexOf("\""));
                                    if (link.contains("/wiki/")) {
                                        System.out.println("https://en.wikipedia.org" + link);
                                    } else if (start.substring(0,2).contains("//")) {
                                        System.out.println("https:" + link);
                                    } else {
                                        System.out.println(link);
                                    }
                            }
                        }
                        line = line.substring(line.indexOf("href") + 4); //deletes "href" so line can be scanned again for another link. returns to while at top
                    }
            }
            reader.close();
        }catch(Exception ex){
            System.out.println(ex);
        }
    }



}
