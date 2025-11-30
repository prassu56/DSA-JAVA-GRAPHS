import java.util.*;

public class ActorGraph {
    private Map<String, List<String>> adjacencyList;

    public ActorGraph() {
        adjacencyList = new HashMap<>();
    }

    // Add a node only
    public void addNode(String actor) {
        adjacencyList.putIfAbsent(actor, new ArrayList<>());
    }

    // Add undirected edge
    public void addEdge(String actor1, String actor2) {
        addNode(actor1);
        addNode(actor2);

        if (!adjacencyList.get(actor1).contains(actor2))
            adjacencyList.get(actor1).add(actor2);

        if (!adjacencyList.get(actor2).contains(actor1))
            adjacencyList.get(actor2).add(actor1);
    }

    // Print graph
    public void printGraph() {
        for (String actor : adjacencyList.keySet()) {
            System.out.println(actor + " -> " + adjacencyList.get(actor));
        }
    }

    // Count neighbors (co-actors) of each actor
    public void countOfAdj() {
        for (String actor : adjacencyList.keySet()) {
            System.out.println(actor + " has " + adjacencyList.get(actor).size() + " co-actors.");
        }
    }

    public static void main(String[] args) {
        ActorGraph g = new ActorGraph();

        // Adding edges as per your scenario
        g.addEdge("ram charan", "jr.ntr");
        g.addEdge("ram charan", "mahesh babu");
        g.addEdge("ram charan", "prabhas");

        g.addEdge("mahesh babu", "allu arjun");
        g.addEdge("prabhas", "yash");
        g.addEdge("allu arjun", "vijay");

        // Print graph
        g.printGraph();

        // Print count of co-actors
        System.out.println("\nCo-actor counts:");
        g.countOfAdj();
    }
}
