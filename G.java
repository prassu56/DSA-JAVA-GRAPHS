import java.util.*;

public class G {
    private Map<Integer, List<Integer>> adjacencyList;

    // Constructor
    public G() {
        adjacencyList = new HashMap<>();
    }

    // Adds a node only (NO AUTO-EDGES)
    public void addNode(int v) {
        adjacencyList.putIfAbsent(v, new ArrayList<>());
    }

    // Adds an undirected edge u -- v
    public void addEdge(int u, int v) {
        addNode(u);
        addNode(v);

        if (!adjacencyList.get(u).contains(v))
            adjacencyList.get(u).add(v);

        if (!adjacencyList.get(v).contains(u))
            adjacencyList.get(v).add(u);
    }

    // Print graph
    public void printGraph() {
        for (int v : adjacencyList.keySet()) {
            System.out.println(v + " -> " + adjacencyList.get(v));
        }
    }

    // Check if two nodes are connected
    public boolean isConnected(int v, int u) {
        return adjacencyList.containsKey(v) && adjacencyList.get(v).contains(u);
    }

    // Remove edge u -- v
    public void removeEdge(int v, int u) {
        if (adjacencyList.containsKey(v))
            adjacencyList.get(v).remove(Integer.valueOf(u));

        if (adjacencyList.containsKey(u))
            adjacencyList.get(u).remove(Integer.valueOf(v));
    }

    // Count total undirected edges
    public int countOfEdges() {
        int count = 0;
        for (int node : adjacencyList.keySet()) {
            count += adjacencyList.get(node).size();
        }
        return count / 2;  // since u->v and v->u both exist
    }

    public static void main(String[] args) {
        G g = new G();

        g.addNode(1);
        g.addNode(2);
        g.addNode(3);

        g.addEdge(1, 2);
        g.addEdge(2, 3);
        g.addEdge(1, 3);

        g.printGraph();

        System.out.println("Is 3 connected to 2? " + g.isConnected(3, 2));

        g.removeEdge(1, 3);
        System.out.println("Is 1 still connected to 3? " + g.isConnected(1, 3));

        System.out.println("After removing edge:");
        g.printGraph();

        System.out.println("Total edges = " + g.countOfEdges());
    }
}
