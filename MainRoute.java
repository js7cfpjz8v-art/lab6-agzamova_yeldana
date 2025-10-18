public class MainRoute {
    public static void main(String[] args) {
        RouteService s = new RouteServiceImpl();
        try {
            s.addRoute(new Route("R1", "Астана", "Алматы", 1210, "Поезд", 720, true));
            s.addRoute(new Route("R2", "Шымкент", "Тараз", 180, "Автобус", 210, true));
            s.addRoute(new Route("R3", "Актобе", "Атырау", 980, "Самолет", 120, true));
        } catch (Exception ignored) {}
        s.printAllRoutes();
        s.searchByTransportType("Автобус").forEach(System.out::println);
        s.filterRoutesByTime(300).forEach(System.out::println);
        System.out.println(s.getDistanceStatistics());
        try { s.deactivateRoute("R2"); } catch (Exception ignored) {}
        s.printAllRoutes();
    }
}
