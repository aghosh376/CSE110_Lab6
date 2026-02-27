package edu.ucsd.maprouter;

public class MapRouter {    
    /**
     * Calculates travel time between two points.
     */
    private IMapsClient mapsClient;

    public MapRouter(IMapsClient mapsClient) {
        this.mapsClient = mapsClient;
    }

    public double calculateTravelTime(String start, String end) {
        double time = mapsClient.getMinutesEstimate(start, end);

        System.out.println("Route found: " + time + " minutes.");
        return time;
    }
}