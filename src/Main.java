import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Map<String, Integer> hashMap = new HashMap<>();
        hashMap.put("Smith", 30);
        hashMap.put("Anderson", 31);
        hashMap.put("Lewis", 29);
        hashMap.put("Cook", 29);
        System.out.println("Display entries in HashMap");
        System.out.println(hashMap + "\n");


        Map<String , Integer> Tree = new TreeMap<>(hashMap);
        System.out.println("Display entries in ascending order of key");
        System.out.println(Tree);
        Map<String , Integer> LinkedHashMap = new LinkedHashMap<>(16,0.75F,true);
        LinkedHashMap.put("Smith", 30);
        LinkedHashMap.put("Anderson", 31);
        LinkedHashMap.put("Lewis", 29);
        LinkedHashMap.put("Cook", 29);
        System.out.println("\nThe age for " + "Lewis is " + LinkedHashMap.get("Lewis"));

    }

}