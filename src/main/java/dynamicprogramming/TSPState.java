package dynamicprogramming;

import java.util.BitSet;
import java.util.Objects;

public class TSPState extends State {

    // TODO specify state fields and constructor
    int city;
    BitSet visited;


    @Override
    int hash() {
        // TODO implement hash of state, see interface
         return Objects.hash(city, visited);
        //  return 0;
    }

    @Override
    boolean isEqual(State s) {
        // TODO implement equality of states, see interface
        //  return false;
        if (!(s instanceof TSPState))
            return false;

        TSPState other = (TSPState) s;

        return city == other.city &&
               visited.equals(other.visited);
    }
    public TSPState(int city, BitSet visited) {
        this.city = city;
        this.visited = (BitSet) visited.clone();
    }
    
}
