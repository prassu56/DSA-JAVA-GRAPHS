import java.util.*;
class Graphs1{
    private Map<Integer, List<Integer>> adjacencyList;
    public Graphs1(){
        adjacencyList=new HashMap<>();
    }
    public void addNode(int v){
        adjacencyList.putIfAbsent(v,new ArrayList<>());
        for(int node:adjacencyList.keySet()){
            if(node!=v){
                addEdge(node,v);
            }
        }
    }
    public void addEdge(int u,int v){
        if(!adjacencyList.containsKey(u))addNode(u);
         if(!adjacencyList.containsKey(v))addNode(v);
         if(!adjacencyList.get(u).contains(v))adjacencyList.get(u).add(v);
          if(!adjacencyList.get(v).contains(u))adjacencyList.get(v).add(u);


    }
    public void printGraph(){
        for(int v:adjacencyList.keySet()){
            System.out.println(v+"->"+adjacencyList.get(v));
        }
    }
    public boolean isConnected(int v, int u){
        if(adjacencyList.containsKey(v)&& adjacencyList.get(v).contains(u)){
        return true;
    }
    return false;
}
public void removeEdge(int v,int u){
if(adjacencyList.containsKey(v)){
    adjacencyList.get(v).remove(Integer.valueOf(u));
}
if(adjacencyList.containsKey(u)){
    adjacencyList.get(u).remove(Integer.valueOf(v));
}
}
public int countofEdges(){
    int count=0;
    for(int node: adjacencyList.keySet()){
        count+=adjacencyList.get(node).size();
    }
    return count;

}
public int countNodes() {
    return adjacencyList.size();
}

    public static void main(String[]args){
        Graphs1 a=new Graphs1();
        a.addNode(6);
        a.addNode(6);
        a.addNode(3);
        a.addNode(5);
        a.addNode(5);
        a.addNode(7);
       a.printGraph();
       a. isConnected(6,2);
       a.removeEdge(6,3);
      System.out.println( a.countofEdges());
      System.out.println("count of nodes"+a.countNodes());
    }
}

