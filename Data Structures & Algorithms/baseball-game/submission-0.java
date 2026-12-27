class Solution {
    public int calPoints(String[] operations) {
        int sum = 0;
        Stack<Integer> record= new Stack<>();
        for(int i=0; i<operations.length; i++){
            if(i>0 && operations[i].equals("C")){
                sum-=record.peek();
                record.pop();
            }
            if(operations[i].matches("[+-]?\\d+")){
                record.push(Integer.parseInt(operations[i]));
                sum+=record.peek();
            }
            if(i>0 && operations[i].equals("D")){
                record.push(record.peek()*2);
                sum+=record.peek();
            }
            if(i>1 && operations[i].equals("+")){
                record.push(record.peek()+record.get(record.size()-2));
                sum+=record.peek();
            }
        }
        return sum;
    }
}