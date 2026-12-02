//Given n pairs of parantheses, write a function to generate all combinations of well-formed parantheses

class Solution{
public List<String> generateParantheses (int n){

  List<String> result = New ArrayList<>();

  backtrack(result, new StringBuilder(), 0 , 0, n);

  return result;

  }
}
