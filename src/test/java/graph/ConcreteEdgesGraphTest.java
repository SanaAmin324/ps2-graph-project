package test.java.graph;

public class ConcreteEdgesGraphTest {
    package graph;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import java.util.Map;
import java.util.Set;

public class ConcreteEdgesGraphTest {

    @Test
    public void testAddVertices() {
        ConcreteEdgesGraph g = new ConcreteEdgesGraph();
        assertTrue(g.add("A"));
        assertTrue(g.add("B"));
        assertFalse(g.add("A")); // duplicate vertex
        Set<String> vertices = g.vertices();
        assertEquals(2, vertices.size());
        assertTrue(vertices.contains("A"));
        assertTrue(vertices.contains("B"));
    }

    @Test
    public void testSetEdges() {
        ConcreteEdgesGraph g = new ConcreteEdgesGraph();
        g.add("A");
        g.add("B");

        assertEquals(0, g.set("A", "B", 5)); // new edge
        assertEquals(5, g.set("A", "B", 10)); // update edge
        assertEquals(10, g.set("A", "B", 0)); // remove edge
    }

    @Test
    public void testRemoveVertex() {
        ConcreteEdgesGraph g = new ConcreteEdgesGraph();
        g.add("A");
        g.add("B");
        g.set("A", "B", 3);

        assertTrue(g.remove("A"));
        assertFalse(g.remove("A"));
        assertTrue(g.vertices().size() == 1 && g.vertices().contains("B"));
    }

    @Test
    public void testSourcesTargets() {
        ConcreteEdgesGraph g = new ConcreteEdgesGraph();
        g.set("A", "B", 5);
        g.set("C", "B", 7);

        Map<String, Integer> sourcesB = g.sources("B");
        assertEquals(2, sourcesB.size());
        assertEquals(5, sourcesB.get("A"));
        assertEquals(7, sourcesB.get("C"));

        Map<String, Integer> targetsA = g.targets("A");
        assertEquals(1, targetsA.size());
        assertEquals(5, targetsA.get("B"));
    }

    @Test
    public void testEdgeToString() {
        ConcreteEdgesGraph.Edge e = new ConcreteEdgesGraph.Edge("A", "B", 5);
        assertEquals("A -> B (5)", e.toString());
    }

    @Test
    public void testGraphToString() {
        ConcreteEdgesGraph g = new ConcreteEdgesGraph();
        g.set("A", "B", 5);
        g.set("B", "C", 10);
        String output = g.toString();
        assertTrue(output.contains("A") && output.contains("B") && output.contains("C"));
        assertTrue(output.contains("A -> B (5)") && output.contains("B -> C (10)"));
    }
}

}
