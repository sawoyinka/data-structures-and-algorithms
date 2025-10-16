package graphs.shortestpaths;

import graphs.Edge;
import graphs.Graph;

import java.util.*;

/**
 * Topological sorting implementation of the {@link ShortestPathSolver} interface for <b>directed acyclic graphs</b>.
 *
 * @param <V> the type of vertices.
 * @see ShortestPathSolver
 */
public class ToposortDAGSolver<V> implements ShortestPathSolver<V> {
    private final Map<V, Edge<V>> edgeTo;
    private final Map<V, Double> distTo;

    /**
     * Constructs a new instance by executing the toposort-DAG-shortest-paths algorithm on the graph from the start.
     *
     * @param graph the input graph.
     * @param start the start vertex.
     */
    public ToposortDAGSolver(Graph<V> graph, V start) {
        edgeTo = new HashMap<>();
        distTo = new HashMap<>();

        edgeTo.put(start, null);
        distTo.put(start, 0.0);

        List<V> result = new ArrayList<>();
        dfsPostOrder(graph,start, new HashSet<>(), result);

        for (int i = result.size() - 1; i >= 0; i--) {
            V vertex = result.get(i);

            for (Edge<V> edge : graph.neighbors(vertex)) {
                V toVertex = edge.to;
                double weight = edge.weight;

                double oldDist = distTo.getOrDefault(toVertex, Double.POSITIVE_INFINITY);
                double newDist = distTo.getOrDefault(vertex, Double.POSITIVE_INFINITY) + weight;

                if (newDist < oldDist) {
                    distTo.put(toVertex, newDist);
                    edgeTo.put(toVertex, edge);
                }
            }
        }
    }

    /**
     * Recursively adds nodes from the graph to the result in DFS postorder from the start vertex.
     *
     * @param graph   the input graph.
     * @param start   the start vertex.
     * @param visited the set of visited vertices.
     * @param result  the destination for adding nodes.
     */
    private void dfsPostOrder(Graph<V> graph, V start, Set<V> visited, List<V> result) {
        visited.add(start);
        for (Edge<V> edge : graph.neighbors(start)) {
            V toVertex = edge.to;
            if (!visited.contains(toVertex)) {
                dfsPostOrder(graph, toVertex, visited, result);
            }
        }
        result.add(start);
    }

    @Override
    public List<V> solution(V goal) {
        List<V> path = new ArrayList<>();
        V curr = goal;
        path.add(curr);
        while (edgeTo.get(curr) != null) {
            curr = edgeTo.get(curr).from;
            path.add(curr);
        }
        Collections.reverse(path);
        return path;
    }
}