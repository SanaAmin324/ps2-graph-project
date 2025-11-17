/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package graph;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Collections;
import java.util.Map;

import org.junit.jupiter.api.Test;

/**
 * Tests for instance methods of Graph.
 * 
 * <p>PS2 instructions: you MUST NOT add constructors, fields, or non-@Test
 * methods to this class, or change the spec of {@link #emptyInstance()}.
 * Your tests MUST only obtain Graph instances by calling emptyInstance().
 * Your tests MUST NOT refer to specific concrete implementations.
 */
public abstract class GraphInstanceTest {
    
    // Testing strategy:
    //   vertices():
    //       - new graph → empty set
    //       - after adding vertices
    //
    //   set():
    //       - add new edge → returns 0
    //       - replace existing edge → returns old weight
    //       - set weight 0 → remove edge
    //
    //   remove():
    //       - remove existing vertex → true
    //       - remove missing vertex → false
    
    /**
     * Overridden by implementation-specific test classes.
     * 
     * @return a new empty graph of the particular implementation being tested
     */
    public abstract Graph<String> emptyInstance();
    
    @Test
    public void testAssertionsEnabled() {
        assertThrows(AssertionError.class, () -> {
            assert false;
        });
    }
    
    @Test
    public void testInitialVerticesEmpty() {
        assertEquals(Collections.emptySet(), emptyInstance().vertices(),
                "expected new graph to have no vertices");
    }

    // ------------------------------------------------------------
    // NEW TESTS ADDED BELOW (MIT-friendly, ADT-level only)
    // ------------------------------------------------------------

    @Test
    public void testAddVertices() {
        Graph<String> g = emptyInstance();
        g.add("A");
        g.add("B");
        assertEquals(2, g.vertices().size(), "graph should contain 2 vertices");
        assertTrue(g.vertices().contains("A"));
        assertTrue(g.vertices().contains("B"));
    }

    @Test
    public void testSetNewEdgeReturnsZero() {
        Graph<String> g = emptyInstance();
        g.add("A");
        g.add("B");

        int old = g.set("A", "B", 5);

        assertEquals(0, old, "adding a new edge should return weight=0");
        assertEquals(Map.of("B", 5), g.sources("B"), "sources(B) incorrect");
        assertEquals(Map.of("A", 5), g.targets("A"), "targets(A) incorrect");
    }

    @Test
    public void testSetReplaceEdgeReturnsOldWeight() {
        Graph<String> g = emptyInstance();
        g.add("A");
        g.add("B");

        g.set("A", "B", 5);        // first edge
        int old = g.set("A", "B", 10); // replace

        assertEquals(5, old, "replacing edge should return OLDER weight");
        assertEquals(Map.of("B", 10), g.targets("A"));
    }

    @Test
    public void testRemoveVertex() {
        Graph<String> g = emptyInstance();
        g.add("A");
        g.set("A", "A", 3);

        assertTrue(g.remove("A"), "should return true when removing existing vertex");
        assertFalse(g.remove("A"), "should return false when removing missing vertex");
        assertTrue(g.vertices().isEmpty(), "graph should now be empty");
    }
}
