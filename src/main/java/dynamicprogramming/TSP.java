package dynamicprogramming;

import java.util.BitSet;
import java.util.LinkedList;
import java.util.List;

import util.tsp.TSPInstance;

public class TSP extends Model<TSPState> {

    TSPInstance instance;
    TSPState root;

    public TSP(TSPInstance instance) {
        // this.instance = instance;
        this.instance = instance;

    BitSet visited = new BitSet(instance.nCities());
    visited.set(0);

    root = new TSPState(0, visited);

        // TODO initialize root state, assuming the salesman starts at city 0
    }

    @Override
    boolean isBaseCase(TSPState state) {
        // TODO checks if the state is a base case
        //  return false;
        return state.visited.cardinality() == instance.nCities();
    }

    @Override
    double getBaseCaseValue(TSPState state) {
        // TODO return the value of the base case, don't forget the salesman must go back to city 0
        //  return 0;
        return instance.distance(state.city, 0);
    }

    @Override
    TSPState getRootState() {
        return root;
    }

    @Override
    List<Transition<TSPState>> getTransitions(TSPState state) {
        // TODO specify the transitions applicable to the given state
        //  return null;
         List<Transition<TSPState>> transitions = new LinkedList<>();

    for (int next = 0; next < instance.nCities(); next++) {

        if (!state.visited.get(next)) {

            BitSet newVisited = (BitSet) state.visited.clone();
            newVisited.set(next);

            TSPState successor =
                new TSPState(next, newVisited);

            double cost =
                instance.distance(state.city, next);

            transitions.add(
                new Transition<>(
                    successor,
                    next,
                    cost
                )
            );
        }
    }

    return transitions;
    }

    @Override
    boolean isMaximization() {
        return false;
    }
    
}
