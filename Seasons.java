enum Season{
    summer,winter,spring,rainy,autumn;
}
public class Seasons{
    public static void main(String[] args) {
        for(Season s : Season.values()){
            System.out.println(s);
        }
    }
}