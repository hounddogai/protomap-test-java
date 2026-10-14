package com.acme.finance.revrec.contract.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedContractAssignmentStores {
    private WeightedContractAssignmentStores() {}

    public static WeightedContractAssignmentStore newMemoryWeightedContractAssignmentStore() {
        return new MemoryWeightedContractAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedContractAssignmentStore newCachedWeightedContractAssignmentStore(WeightedContractAssignmentStore inner, int ttl, Clock clock) {
        return new CachedWeightedContractAssignmentStore(
                inner,
                Caches.<WeightedContractAssignment>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<WeightedContractAssignment> findWeightedContractAssignments(WeightedContractAssignmentStore store, WeightedContractAssignmentQuery query) {
        return query.apply(store.list());
    }
}
