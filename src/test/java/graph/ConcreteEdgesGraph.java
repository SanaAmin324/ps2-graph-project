package graph;

import java.util.*;

/**
 * Weighted directed graph implemented using a list of edges and a set of vertices.
 * 
 * Abstraction Function:
 *   AF(vertices, edges) = a directed graph where `vertices` contains all graph vertices
 *                          and `edges` contains all edges with their source, target, and weight.
 * 
 * Representation Invariant:
 *   - vertices is non-null, edges is non-null
 *   - every edge in edges has a source and target in vertices
 *   - every edge has positive weight
 * 
 * Rep Exposure:
 *   - Defensive copies are returned in observers to prevent external modification.
 */
public class ConcreteEdgesGraph implements Graph<String> {

    private final Set<String> vertices = new HashSet<>();
    private final List<Edge> edges = new ArrayList<>();

    // ----------------------------
    // Constructor
    // ----------------------------
    public ConcreteEdgesGraph() {
        checkRep();
    }

    // ----------------------------
    // Graph methods
    // ----------------------------
    @Override
    public boolean add(String vertex) {
        Objects.requireNonNull(vertex);
        boolean added = vertices.add(vertex);
        checkRep();
        return added;
    }

    @Override
    public int set(String source, String target, int weight) {
        Objects.requireNonNull(source);
        Objects.requireNonNull(target);
        if (weight < 0) throw new IllegalArgumentException("weight cannot be negative");

        add(source);
        add(target);

        int oldWeight = 0;
        Iterator<Edge> it = edges.iterator();
        while (it.hasNext()) {
            Edge e = it.next();
            if (e.getSource().equals(source) && e.getTarget().equals(target)) {
                oldWeight = e.getWeight();
                it.remove();
                break;
            }
        }
        if (weight > 0) edges.add(new Edge(source, target, weight));
        checkRep();
        return oldWeight;
    }

    @Override
    public boolean remove(String vertex) {
        Objects.requireNonNull(vertex);
        boolean removed = vertices.remove(vertex);
        if (removed) {
            edges.removeIf(e -> e.getSource().equals(vertex) || e.getTarget().equals(vertex));
        }
        checkRep();
        return removed;
    }

    @Override
    public Set<String> vertices() {
        return Collections.unmodifiableSet(new HashSet<>(vertices));
    }

    @Override
    public Map<String, Integer> sources(String target) {
        Objects.requireNonNull(target);
        Map<String, Integer> result = new HashMap<>();
        for (Edge e : edges) {
            if (e.getTarget().equals(target)) {
                result.put(e.getSource(), e.getWeight());
            }
        }
        return result;
    }

    @Override
    public Map<String, Integer> targets(String source) {
        Objects.requireNonNull(source);
        Map<String, Integer> result = new HashMap<>();
        for (Edge e : edges) {
            if (e.getSource().equals(source)) {
                result.put(e.getTarget(), e.getWeight());
            }
        }
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Vertices: " + vertices + "\nEdges:\n");
        for (Edge e : edges) {
            sb.append("  ").append(e).append("\n");
        }
        return sb.toString();
    }

    // ----------------------------
    // Rep Invariant Checker
    // ----------------------------
    private void checkRep() {
        assert vertices != null : "vertices set is null";
        assert edges != null : "edges list is null";
        for (Edge e : edges) {
            assert vertices.contains(e.getSource()) : "edge source not in vertices";
            assert vertices.contains(e.getTarget()) : "edge target not in vertices";
            assert e.getWeight() > 0 : "edge weight not positive";
        }
    }

    // ----------------------------
    // Edge class (immutable)
    // ----------------------------
    public static class Edge {
        private final String source;
        private final String target;
        private final int weight;

        public Edge(String source, String target, int weight) {
            if (source == null || target == null) throw new IllegalArgumentException("source/target cannot be null");
            if (weight <= 0) throw new IllegalArgumentException("weight must be positive");
            this.source = source;
            this.target = target;
            this.weight = weight;
        }

        public String getSource() { return source; }
        public String getTarget() { return target; }
        public int getWeight() { return weight; }

        @Override
        public String toString() {
            return source + " -> " + target + " (" + weight + ")";
        }
    }
}
