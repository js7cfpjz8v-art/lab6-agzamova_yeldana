import java.util.*;

class Route {
    private String routeId;
    private String origin;
    private String destination;
    private double distance;
    private String transportType;
    private int estimatedTimeMinutes;
    private boolean isActive;

    public Route(String routeId, String origin, String destination, double distance, String transportType, int estimatedTimeMinutes, boolean isActive) {
        this.routeId = routeId;
        this.origin = origin;
        this.destination = destination;
        this.distance = distance;
        this.transportType = transportType;
        this.estimatedTimeMinutes = estimatedTimeMinutes;
        this.isActive = isActive;
    }

    public String getRouteId() { return routeId; }
    public String getOrigin() { return origin; }
    public String getDestination() { return destination; }
    public double getDistance() { return distance; }
    public String getTransportType() { return transportType; }
    public int getEstimatedTimeMinutes() { return estimatedTimeMinutes; }
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }

    @Override
    public String toString() {
        return String.format("%s: %s → %s | %.1f км | %s | %d мин | Активен: %b", routeId, origin, destination, distance, transportType, estimatedTimeMinutes, isActive);
    }
}

interface RouteService {
    boolean addRoute(Route route) throws IllegalArgumentException;
    boolean deactivateRoute(String routeId) throws Exception;
    List<Route> searchByTransportType(String transportType);
    Map<String, Double> getDistanceStatistics();
    List<Route> filterRoutesByTime(int maxTimeMinutes);
    void printAllRoutes();
}

class RouteServiceImpl implements RouteService {
    private final Map<String, Route> routeMap = new HashMap<>();

    @Override
    public boolean addRoute(Route route) throws IllegalArgumentException {
        if (route == null || route.getRouteId() == null || route.getRouteId().isEmpty()) throw new IllegalArgumentException();
        if (route.getDistance() <= 0) throw new IllegalArgumentException();
        if (routeMap.containsKey(route.getRouteId())) throw new IllegalArgumentException();
        routeMap.put(route.getRouteId(), route);
        return true;
    }

    @Override
    public boolean deactivateRoute(String routeId) throws Exception {
        if (routeId == null || routeId.isEmpty()) throw new Exception();
        Route route = routeMap.get(routeId);
        if (route == null) throw new Exception();
        route.setActive(false);
        return true;
    }

    @Override
    public List<Route> searchByTransportType(String transportType) {
        List<Route> result = new ArrayList<>();
        if (transportType == null) return result;
        for (Route r : routeMap.values()) if (r != null && transportType.equalsIgnoreCase(r.getTransportType())) result.add(r);
        return result;
    }

    @Override
    public Map<String, Double> getDistanceStatistics() {
        Map<String, Double> stats = new HashMap<>();
        if (routeMap.isEmpty()) {
            stats.put("Total", 0.0);
            stats.put("Max", 0.0);
            stats.put("Min", 0.0);
            return stats;
        }
        double total = 0, max = 0, min = Double.MAX_VALUE;
        for (Route r : routeMap.values()) {
            total += r.getDistance();
            if (r.getDistance() > max) max = r.getDistance();
            if (r.getDistance() < min) min = r.getDistance();
        }
        stats.put("Total", total);
        stats.put("Max", max);
        stats.put("Min", min);
        return stats;
    }

    @Override
    public List<Route> filterRoutesByTime(int maxTimeMinutes) {
        List<Route> result = new ArrayList<>();
        for (Route r : routeMap.values()) if (r != null && r.getEstimatedTimeMinutes() <= maxTimeMinutes) result.add(r);
        return result;
    }

    @Override
    public void printAllRoutes() {
        if (routeMap.isEmpty()) System.out.println("Маршруты отсутствуют");
        else for (Route r : routeMap.values()) System.out.println(r);
    }
}

