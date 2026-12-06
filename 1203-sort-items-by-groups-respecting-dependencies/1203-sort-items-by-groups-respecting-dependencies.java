class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        
        for (int i = 0; i<n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        List<Integer>[] itemsGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[m];

        for (int i = 0; i<n; i++) {
            itemsGraph[i] = new ArrayList<>();
        }

        for (int i = 0; i<m; i++) {
            groupGraph[i] = new ArrayList<>();
        }

        int[] indegreeItems = new int[n];
        int[] indegreeGroup = new int[m];
        for (int i = 0; i<n; i++) {
            
            for (int prev : beforeItems.get(i)) {
                
                itemsGraph[prev].add(i);
                indegreeItems[i]++;

                if (group[i] != group[prev]) {
                    int prevGroupItem = group[prev];
                    int currGroupItem = group[i];

                    groupGraph[prevGroupItem].add(currGroupItem);
                    indegreeGroup[currGroupItem]++;
                }

            }
        }

        List<Integer> itemOrder = topoSort(itemsGraph, indegreeItems);
        List<Integer> groupOrder = topoSort(groupGraph, indegreeGroup);

        Map<Integer, List<Integer>> groupToItems = new HashMap<>();
        for (int item : itemOrder) {
            int itemGroup = group[item];
            
            if (!groupToItems.containsKey(itemGroup)) {
                groupToItems.put(itemGroup, new ArrayList<>());
            }
            groupToItems.get(itemGroup).add(item);
        }

        List<Integer> res = new ArrayList<>();
        for (int grp : groupOrder) {
            for (int itm : groupToItems.getOrDefault(grp, List.of())) {
                res.add(itm);
            }
        }

        int[] result = new int[res.size()];

        for (int i = res.size()-1; i>=0; i--) {
            result[i] = res.get(i);
        }

        return result;
    }

    List<Integer> topoSort(List<Integer>[] adjList, int[] indeg) {
        Queue<Integer> q = new LinkedList<>();
        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i<indeg.length; i++) {
            if (indeg[i] == 0) {
                q.add(i);
            }
        }

        while (!q.isEmpty()) {
            int item = q.poll();
            ans.add(item);

            for (int nei : adjList[item]) {
                indeg[nei]--;

                if (indeg[nei] == 0) {
                    q.add(nei);
                }
            }
        }

        return ans.size() == adjList.length ? ans : new ArrayList<>();
    }    
}