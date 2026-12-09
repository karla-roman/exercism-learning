public class Lasagna {
    // TODO: define the 'expectedMinutesInOven()' method
    public int expectedMinutesInOven(){
        return 40;
    }

    // TODO: define the 'remainingMinutesInOven()' method
    public int remainingMinutesInOven(int time){
        int expected = new Lasagna().expectedMinutesInOven();
        return expected - time;
    }
    
    // TODO: define the 'preparationTimeInMinutes()' method
    public int preparationTimeInMinutes(int layers){
        int prepTime = layers * 2;
        return prepTime;
    }
    
    // TODO: define the 'totalTimeInMinutes()' method
    public int totalTimeInMinutes(int layers, int time){
        int prepTime = new Lasagna().preparationTimeInMinutes(layers);
        int totalTime = time + prepTime;
        return totalTime;
    }
    
}
