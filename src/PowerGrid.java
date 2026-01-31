import java.io.*;
import java.util.*;

/**
 * Capstone Project: Powergrid Minimum Spanning Tree
 * @author Ikenna AKali
 * @version 1.0.1 December 15, 2025
 */

public class PowerGrid {
    private int numVertices;
    private List<List<Edge>> adjacencyList;

    public PowerGrid(int numVertices)
    {
        this.numVertices = numVertices;
        this.adjacencyList = new ArrayList<>();

        for(int i =0; i < numVertices; i++)
        {
            adjacencyList.add(new ArrayList<Edge>());
        }
    }

    public void addEdge(int a, int b, int weight, String name)
    {
        Edge edge1 = new Edge(b, weight, name);
        adjacencyList.get(a).add(edge1);

        Edge edge2 = new Edge(a, weight, name);
        adjacencyList.get(b).add(edge2);
    }

    public List<Edge> computeMST()
    {
        List<Edge> mst = new ArrayList<>();
        long[] minDist = new long[numVertices];

        Arrays.fill(minDist, Long.MAX_VALUE);// fills array with the largest possible value as minDist

        Edge[] parentEdge = new Edge[numVertices];

        boolean[] visited = new boolean[numVertices];

        PriorityQueue<Node> nodes = new PriorityQueue<>();

        minDist[0] = 0;
        nodes.add(new Node(0, 0));

        while(!nodes.isEmpty())
        {
            Node target = nodes.poll();
            if(visited[target.vertex])
            {
                continue;
            }

            visited[target.vertex] = true;

            for(Edge i: adjacencyList.get(target.vertex))
            {
                if(!visited[i.destination])
                {
                    if(i.weight <minDist[i.destination])
                    {
                        minDist[i.destination] = i.weight;
                        parentEdge[i.destination] = i;
                        nodes.add(new Node(i.destination, i.weight));
                    }
                }
            }


        }

        for(int i = 1; i < numVertices; i++)
        {
            mst.add(i-1, parentEdge[i]);
        }



        return mst;


    }

    public void printResults(List<Edge> solution)
    {

        if(solution.size() < numVertices -1)
        {
            System.out.println("No solution.");
            System.exit(0);
        }

        long weightSum = 0;

        for(Edge i: solution)
        {
            weightSum += i.weight;
        }

        // Sorts the list in-place based on street names (A -> Z) and tie breaks with edge weight
        Collections.sort(solution, Comparator.comparing((Edge e) -> e.street).thenComparingDouble(e -> e.weight));

        System.out.println("Total wire length (meters): " + weightSum);

        for(Edge i: solution)
        {
            System.out.println(i.street + " [" + i.weight + "]");
        }
    }


    public static void main(String[] args)  {

        if(args.length != 1)
        {
            System.err.print("Usage: java PowerGrid <input file>");
            System.exit(1);
        }
        File file = new File(args[0]);

        try {

            //Scanner Reader
            Scanner sc = new Scanner(file);

            //Uncovers any hidden I/O errors by scanner
            if(sc.ioException() != null)
            {
                throw new IOException("whoops");
            }
            int n = Integer.parseInt(sc.nextLine());

            //CHeck num vertices
            if(n > 1000 || n < 1 )
            {
                System.err.print("Error: Invalid number of vertices '"+ n +"' on line 1.");
                System.exit(1);
            }
            //Create graph
            PowerGrid map = new PowerGrid(n);

            //Duplicate Edge Hashset
            HashSet<String> seenEdges = new HashSet<>();


            int count = 2; //Line counter

            //Loops through edges
            while (sc.hasNextLine()) {
                String line = sc.nextLine();

                //Checks for right number of components
                String[] edge = line.split(",");
                if(edge.length != 4)
                {
                    System.err.print("Error: Invalid edge data '"+ line +"' on line " + count +".");
                    System.exit(1);
                }

                int u = 0,v = 0, weight = 0;

                //Check for valid vertex
                try {
                    u = Integer.parseInt(edge[0]);

                    if(u > n || u < 1)
                    {
                        throw new NumberFormatException("whoops");
                    }
                }catch(NumberFormatException e)
                {
                    System.err.print("Error: Starting vertex " + "'" + edge[0] + "' on line " +
                            count +" is not among valid values " + "1-" + n + ".");
                    System.exit(1);
                }


                try {
                    v = Integer.parseInt(edge[1]);

                    if(v > n || v < 1)
                    {
                        throw new NumberFormatException("whoops");
                    }
                }catch(NumberFormatException e)
                {
                    System.err.print("Error: Ending vertex " + "'" + edge[1] + "' on line " +
                            count +" is not among valid values " + "1-" + n + ".");
                    System.exit(1);
                }



                try {
                    weight = Integer.parseInt(edge[2]);
                    if (weight < 1) {
                        throw new NumberFormatException("whoops");
                    }
                }catch(NumberFormatException e)
                {
                    System.err.print("Error: Invalid edge weight '" + edge[2] + "' on line " + count + ".");
                    System.exit(1);
                }

                String street = edge[3].trim();

                int min = Math.min(u,v);
                int max = Math.max(u,v);
                String key = max +"-" + min;

                if(seenEdges.contains(key))
                {
                    System.err.print("Error: Duplicate edge '"+ line +"' " +
                            "found on line " + count+ ".");
                    System.exit(1);
                }
                seenEdges.add(key);
                map.addEdge(u-1,v-1,weight, street);

                count++;
            }

            if(n-1 > count -2)
            {
                System.out.println("No solution.");
                System.exit(0);
            }

            List<Edge> solution = map.computeMST();
            map.printResults(solution);

        }catch (FileNotFoundException e) {
           System.err.print("Error: Cannot open file '" + file +"'.");
           System.exit(1);
        }catch(IOException e)
        {
            System.err.print("Error: An I/O error occurred reading '"+ file +"'.");
            System.exit(1);
        }







    }



}
