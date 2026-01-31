/**
 * Capstone Project: Power grid Minimum Spanning Tree
 * @author Ikenna AKali
 * @version 1.0.1 December 15, 2025
 */
public class Node implements Comparable<Node> {

    int vertex;
    long cost;

    public Node(int vertex, long cost)
    {
        this.vertex = vertex;
        this.cost = cost;
    }

    @Override
    public int compareTo(Node other)
    {
        return Long.compare(this.cost, other.cost);
    }

}


