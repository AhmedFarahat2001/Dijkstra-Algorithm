/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dijkstra2;
import java.util.Scanner;
import java.lang.ArrayIndexOutOfBoundsException;
import java.lang.StackOverflowError;
/**
 *
 * @author i system
 */
public class Dijkstra2 {

    /**
     * @param args the command line arguments
     */
    private static final int NO_PARENT = -1; 
  
    // Function that implements Dijkstra's 
    // single source shortest path 
    // algorithm for a graph represented  
    // using adjacency matrix 
    // representation 
    private static void dijkstratrans(int[][] AM, 
                                        int sV, int dest) 
    { 
        int nV = AM[0].length; 
  
        // minitimes[i] will hold the 
        // shortest time from src to i 
        int[] minitimes = new int[nV]; 
        // added[i] will true if vertex i is 
        // included / in shortest path tree 
        // or shortest time from src to  
        // i is finalized 
        boolean[] visited = new boolean[nV]; 
  
        // Initialize all times as  
        // INFINITE and added[] as false 
        for (int vi = 0; vi < nV; vi++) 
        { 
            minitimes[vi] = Integer.MAX_VALUE; 
            visited[vi] = false; 
        } 
          
        // time of source vertex from 
        // itself is always 0 
        minitimes[sV] = 0; 
  
        // Parent array to store shortest 
        // path tree 
        int[] parents = new int[nV]; 
         // The starting vertex does not  
        // have a parent 
        parents[sV] = NO_PARENT; 
  
        // Find shortest path for all  
        // vertices 
        for (int i = 1; i < nV; i++) 
        { 
  
            // Pick the minimum time vertex 
            // from the set of vertices not yet 
            // processed. nearestVertex is  
            // always equal to startNode in  
            // first iteration. 
            int closestVertex = -1; 
            int shortesttime = Integer.MAX_VALUE; 
             for (int vi = 0; 
                     vi < nV;  
                     vi++) 
            { 
                if (!visited[vi] && 
                    minitimes[vi] <  
                    shortesttime)  
                { 
                    closestVertex = vi; 
                    shortesttime = minitimes[vi]; 
                } 
            } 
    
            // Mark the picked vertex as 
            // processed 
            visited[closestVertex] = true; 
               // Update time value of the 
            // adjacent vertices of the 
            // picked vertex. 
            for (int vi = 0; 
                     vi < nV;  
                     vi++)  
            { 
                int edgetime = AM[closestVertex][vi]; 
                  
                if (edgetime > 0
                    && ((shortesttime + edgetime) <  
                        minitimes[vi]))  
                { 
                    parents[vi] = closestVertex; 
                    minitimes[vi] = shortesttime + edgetime; 
                                                        
                } 
                
               
                
            } 
          
              int flag=1;
              int vi=sV;
              while(flag!=1 && vi < nV)
            { 
                
                int edgetime = AM[closestVertex][vi]; 
                  
                if (edgetime > 0
                    && ((shortesttime + edgetime) >  
                        minitimes[vi])&& vi!=dest)  
                { 
                    printSolution(vi,minitimes,parents,dest);
                    dijkstratrans(AM, vi , dest);
                                                       
                } 
                vi++;
                
               break;
                
            } 
           
           
            
        } 
          
  
        printSolution(sV, minitimes, parents,dest); 
    } 
    // A utility function to print  
    // the constructed times 
    // array and shortest paths 
    private static void printSolution(int sV, 
                                      int[] times, 
                                      int[] parents, int dest) 
    { 
        int nV = times.length; 
        System.out.print("Vertex\t time cost\t\tPath"); 
          
     /* for (int vertexIndex = 0;  
                 vertexIndex < nVertices;  
                 vertexIndex++)  
        { */
            if (dest != sV)  
            { 
                System.out.print("\n" + sV + " -> "); 
                System.out.print(dest + "\t\t"); 
                System.out.print(times[dest] +"\t\t"); 
               printPath(dest, parents); 
            } 
        //} 
        
    } 
     // Function to print shortest path 
    // from source to currentVertex 
    // using parents array 
    private static void printPath(int currentVertex, 
                                  int[] parents) 
    { 
          
        // Base case : Source node has 
        // been processed 
        if (currentVertex == NO_PARENT) 
        { 
            return; 
        } 
        printPath(parents[currentVertex], parents); 
        System.out.print(currentVertex + " "); 
    } 
    
    public static void main(String[] args) {
        // TODO code application logic here
        int nv;
        System.out.println("please enter the number of planets:");
        Scanner input = new Scanner(System.in);
        nv= input.nextInt();
        System.out.println("please enter the source:");
        Scanner input1 = new Scanner(System.in);
        int source=input1.nextInt();
       System.out.println("please enter the destination:");
        Scanner input2 = new Scanner(System.in);
        int destination=input2.nextInt();
        System.out.println("please enter the weights:");
        try{
         int[][] graph = new int[nv][nv];
         Scanner obj= new Scanner(System.in);
         for(int i=0;i<graph.length;i++){
             for(int j=0;j<graph[i].length;j++){
                 graph[i][j]= obj.nextInt();
             }
         }
         /*for(int i=0;i<graph.length;i++){
             for(int j=0;j<graph[i].length;j++){
                 System.out.println(" "+graph[i][j]);
             }
         }
         System.out.println("");*/
        
                 dijkstratrans(graph, source , destination);
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println(e.getMessage());
        }
        
    }
    
}
