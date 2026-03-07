import java.util.*;

public class HashTableProblems {

    // Problem1
    static void usernameCheck() {
        HashSet<String> users = new HashSet<>();
        users.add("john_doe");

        System.out.println("john_doe available? " + !users.contains("john_doe"));
        System.out.println("jane_smith available? " + !users.contains("jane_smith"));
    }

    // Problem2
    static void flashSale() {
        HashMap<String,Integer> stock = new HashMap<>();
        stock.put("PHONE",5);

        int s = stock.get("PHONE");
        if(s>0){
            stock.put("PHONE",s-1);
            System.out.println("Purchase success. Remaining "+(s-1));
        }
    }

    // Problem3
    static void dnsCache() {
        HashMap<String,String> cache = new HashMap<>();
        cache.put("google.com","172.217.14.206");

        System.out.println("DNS Lookup: "+cache.get("google.com"));
    }

    // Problem4
    static void plagiarism() {
        String a="java programming language";
        String b="java language tutorial";

        Set<String> s1=new HashSet<>(Arrays.asList(a.split(" ")));
        Set<String> s2=new HashSet<>(Arrays.asList(b.split(" ")));

        s1.retainAll(s2);

        System.out.println("Matching words: "+s1);
    }

    // Problem5
    static void analytics() {
        HashMap<String,Integer> views=new HashMap<>();
        views.put("/home",10);
        views.put("/about",5);

        System.out.println("Page views "+views);
    }

    // Problem6
    static void rateLimiter() {
        HashMap<String,Integer> map=new HashMap<>();
        map.put("client",1);

        System.out.println("Requests: "+map.get("client"));
    }

    // Problem7
    static void autocomplete() {
        HashMap<String,Integer> search=new HashMap<>();
        search.put("java tutorial",200);

        System.out.println("Suggestions "+search);
    }

    // Problem8
    static void parking() {
        String[] slots=new String[5];
        slots[0]="ABC123";

        System.out.println("Vehicle parked "+slots[0]);
    }

    // Problem9
    static void twoSum() {
        int[] arr={500,300,200};
        HashMap<Integer,Integer> map=new HashMap<>();

        int target=500;

        for(int n:arr){
            if(map.containsKey(target-n)){
                System.out.println("Pair "+n+" "+(target-n));
                return;
            }
            map.put(n,1);
        }
    }

    // Problem10
    static void cache() {
        HashMap<String,String> L1=new HashMap<>();
        HashMap<String,String> L2=new HashMap<>();

        L2.put("video","data");

        if(L1.containsKey("video"))
            System.out.println("L1 HIT");
        else if(L2.containsKey("video"))
            System.out.println("L2 HIT");
    }

    public static void main(String[] args) {

        usernameCheck();
        flashSale();
        dnsCache();
        plagiarism();
        analytics();
        rateLimiter();
        autocomplete();
        parking();
        twoSum();
        cache();
    }
}