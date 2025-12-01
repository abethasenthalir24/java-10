public enum TrafficLight {
    RED(30),
    YELLOW(5),
    GREEN(25);

    private final int durationInSeconds;

    TrafficLight(int durationInSeconds) {
        this.durationInSeconds = durationInSeconds;
    }

    public int getDuration() {
        return durationInSeconds;
    }
    
    public static void main(String[] args) {
        for (TrafficLight light : TrafficLight.values()) {
            System.out.println(light + " light stays for " 
                               + light.getDuration() + " seconds.");
        }
    }
}


