//Mfincane
//Yolisa
//4449094
// CSC212 2024 Practical 1 Term 4
import java.io.*;
import java.util.*;

// Edge class for Kruskal
class Edge implements Comparable<Edge> {
    String src, dest;// two cities connected by the road
    int weight;// repair cost

    public Edge(String s, String d, int w) {
        src = s;
        dest = d;
        weight = w;
    }
    // compare edges in ascending order by weight
    public int compareTo(Edge other) {
        return this.weight - other.weight;
    }
}

// Disjoint Set (Union-Find) for Kruskal to detect cycles
class DisjointSet {
    private Map<String, String> parent = new HashMap<>();
    public void makeSet(String item) {
        parent.put(item, item);
    }
    // finding the root of a set with path compression
    public String find(String item) {
        if (!parent.get(item).equals(item))
            parent.put(item, find(parent.get(item))); // path compression
        return parent.get(item);
    }
    // union sets
    public void union(String set1, String set2) {
        String root1 = find(set1);
        String root2 = find(set2);
        if (!root1.equals(root2)) {
            parent.put(root1, root2);
        }
    }
}
// this is the main class containing kruskal(question1) and prim(question2) implementation
public class RoadNetworkMST {

    // Question1: Kruskal Implementation
    public static int kruskalMST(List<Edge> edges, Set<String> nodes, String outputFile) throws IOException {
        Collections.sort(edges); // sort by weight
        DisjointSet ds = new DisjointSet();

        for (String node : nodes) {
            ds.makeSet(node);
        }

        int totalCost = 0;// mst total cost
        List<Edge> mst = new ArrayList<>();
        // adges in ascending order

        for (Edge e : edges) {
            String root1 = ds.find(e.src);
            String root2 = ds.find(e.dest);
            // If adding edge does not form a cycle, include it
            if (!root1.equals(root2)) {
                ds.union(root1, root2);
                mst.add(e);
                totalCost += e.weight;
            }
        }

        // Write output to file
        try (PrintWriter pw = new PrintWriter(new FileWriter(outputFile))) {
            pw.println("- Minimum cost of keeping the cities connected is " + totalCost);
            pw.println("- Algorithm used is Kruskal because it efficiently finds MST from edge lists.");
        }
        //printing results
        System.out.println("Q1 - Minimum cost of keeping the cities connected is " + totalCost);
        System.out.println("Q1 - Algorithm used is Kruskal because it efficiently finds MST from edge lists.");

        return totalCost;
    }

    // Question2: Prim Implementation
    public static int primMST(Map<String, List<Edge>> graph, String start, String outputFile) throws IOException {
        PriorityQueue<Edge> pq = new PriorityQueue<>();//min-heap
        Set<String> visited = new HashSet<>();// tracking visited cities
        int totalCost = 0;
        // starting from arbitrary node
        visited.add(start);
        pq.addAll(graph.get(start));
        //exploring adges using while
        while (!pq.isEmpty()) {
            Edge e = pq.poll();
            if (visited.contains(e.dest)) continue;

            visited.add(e.dest);
            totalCost += e.weight;
            //add new adges from the newly visited node

            for (Edge next : graph.get(e.dest)) {
                if (!visited.contains(next.dest)) {
                    pq.add(next);
                }
            }
        }

        // Write output to file
        try (PrintWriter pw = new PrintWriter(new FileWriter(outputFile))) {
            pw.println("- Minimum cost of keeping the cities connected after the road network is repaired is " + totalCost);
            pw.println("- Algorithm used is Prim’s because it grows the MST efficiently using adjacency lists.");
        }
        // Printing the result
        System.out.println("Q2 - Minimum cost of keeping the cities connected after the road network is repaired is " + totalCost);
        System.out.println("Q2 - Algorithm used is Prim’s because it grows the MST efficiently using adjacency lists.");

        return totalCost;
    }

    // MAIN method
    public static void main(String[] args) throws Exception {
        // Load Graph 1 (for Kruskal)
        List<Edge> edges1 = new ArrayList<>();
        Set<String> nodes1 = new HashSet<>();
        try (Scanner sc = new Scanner(new File("C:\\Users\\yolzm\\Downloads\\graph1_input (1).txt"))) {
            while (sc.hasNext()) {
                String u = sc.next();//first city
                String v = sc.next();//second city
                int w = sc.nextInt();//cost
                edges1.add(new Edge(u, v, w));
                nodes1.add(u);
                nodes1.add(v);
            }
        }
        kruskalMST(edges1, nodes1, "C:\\Users\\yolzm\\Downloads\\output1.txt");

        // Load Graph 2 (for Prim)
        Map<String, List<Edge>> graph2 = new HashMap<>();
        try (Scanner sc = new Scanner(new File("C:\\Users\\yolzm\\OneDrive\\graph2_input (1).txt"))) {
            while (sc.hasNext()) {
                String u = sc.next();// first city
                String v = sc.next();// second city
                int w = sc.nextInt();//cost

                graph2.putIfAbsent(u, new ArrayList<>());
                graph2.putIfAbsent(v, new ArrayList<>());
                graph2.get(u).add(new Edge(u, v, w));
                graph2.get(v).add(new Edge(v, u, w));
            }
        }

        // Arbitrary start node (e.g., first city)
        String startNode = graph2.keySet().iterator().next();
        primMST(graph2, startNode, "C:\\Users\\yolzm\\Downloads\\output2 (2).txt");
    }
}
