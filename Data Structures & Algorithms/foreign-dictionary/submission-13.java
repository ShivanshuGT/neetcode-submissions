class Pair{
    int nodeValue;
    int weight;

    Pair(int nodeValue, int weight){
        this.nodeValue = nodeValue;
        this.weight = weight;
    }
}


class Solution {

    private Map<Character, Integer> findDistinctChars(String[] words){
        int n = words.length;
        Map<Character, Integer> ans = new HashMap<>();

        for(int i = 0; i < n; i++){
            String word = words[i];
            for(char ch : word.toCharArray()){
                if(!ans.containsKey(ch)){
                    ans.put(ch, 1);
                }
            }
        }
        return ans;
    }

    private Map<Integer, List<Pair>> buildGraph(String[] words, Map<Character, Integer> distinctChars){
        Map<Integer, List<Pair>> graph = new HashMap<>();

        for(Map.Entry<Character, Integer> entry : distinctChars.entrySet()){
            List<Pair> ls = new ArrayList<>();
            graph.put(entry.getKey() - 'a', ls);
        }

        int n = words.length;

        for(int i = 0; i < n-1; i++){
            String word1 = words[i];
            String word2 = words[i+1];

            int j = 0;

            int n1 = word1.length();
            int n2 = word2.length();

            while(j < n1 && j < n2){
                if(word1.charAt(j) != word2.charAt(j)){
                    // there is an edge now
                    graph.get(word1.charAt(j) - 'a').add(new Pair(word2.charAt(j) - 'a', 1));
                    break;
                }
                j += 1;
            }
        }

        return graph;


    }

    private boolean checkForSubstringPossibility(String[] words){
        int n = words.length;

        for(int i = 0; i < n-1; i++){
            String a = words[i];
            String b = words[i+1];

            if(!a.equals(b) && a.contains(b)){
                return false;
            }
        }
        return true;
    }

    private String findPossibleSequence(String[] words, Map<Character, Integer> distinctChars){
        Map<Integer, List<Pair>> graph = buildGraph(words, distinctChars);

        // do toposort now

        Map<Integer, Integer> topoSort = new HashMap<>();
        for(Map.Entry<Character, Integer> entry : distinctChars.entrySet()){
            topoSort.put(entry.getKey() - 'a', 0);
        }

        // traversing over the edges
        for(Map.Entry<Integer, List<Pair>> entry : graph.entrySet()){
            List<Pair> edges = entry.getValue();

            for(Pair edge : edges){
                topoSort.put(edge.nodeValue, topoSort.get(edge.nodeValue) + 1);
            }
        }

        Queue<Integer> queue = new LinkedList<>();

        for(Map.Entry<Integer, Integer> entry : topoSort.entrySet()){
            if(entry.getValue() == 0){
                queue.add(entry.getKey());
            }
        }

        StringBuilder ans = new StringBuilder();

        while(!queue.isEmpty()){
            int node = queue.poll();
            ans.append((char)(node + 'a'));

            List<Pair> neighbors = graph.get(node);
            for(Pair neighbor : neighbors){
                topoSort.put(neighbor.nodeValue, topoSort.get(neighbor.nodeValue) - 1);
                if(topoSort.get(neighbor.nodeValue) == 0){
                    queue.add(neighbor.nodeValue);
                }
            }

        }

        if(topoSort.size() != ans.length()){
            return "";
        }

        return ans.toString();


    }
    public String foreignDictionary(String[] words) {
        if(!checkForSubstringPossibility(words)){
            return "";
        }
        Map<Character, Integer> distinctChars = findDistinctChars(words);
        return findPossibleSequence(words, distinctChars);
      
    }
}
