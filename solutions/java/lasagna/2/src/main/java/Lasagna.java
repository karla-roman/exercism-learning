public class Lasagna {
    public int expectedMinutesInOven(){
        return 40;
    }

    public int remainingMinutesInOven(int time){
        int expected = new Lasagna().expectedMinutesInOven();
        return expected - time;
    }
    
    public int preparationTimeInMinutes(int layers){
        int prepTime = layers * 2;
        return prepTime;
    }
    
    public int totalTimeInMinutes(int layers, int time){
        int prepTime = new Lasagna().preparationTimeInMinutes(layers);
        int totalTime = time + prepTime;
        return totalTime;
    }
}
