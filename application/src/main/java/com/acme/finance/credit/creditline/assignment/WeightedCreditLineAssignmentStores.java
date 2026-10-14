package com.acme.finance.credit.creditline.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedCreditLineAssignmentStores {
    private WeightedCreditLineAssignmentStores() {}

    public static WeightedCreditLineAssignmentStore newMemoryWeightedCreditLineAssignmentStore() {
        return new MemoryWeightedCreditLineAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedCreditLineAssignmentStore newCachedWeightedCreditLineAssignmentStore(WeightedCreditLineAssignmentStore inner, int ttl, Clock clock) {
        return new CachedWeightedCreditLineAssignmentStore(
                inner,
                Caches.<WeightedCreditLineAssignment>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<WeightedCreditLineAssignment> findWeightedCreditLineAssignments(WeightedCreditLineAssignmentStore store, WeightedCreditLineAssignmentQuery query) {
        return query.apply(store.list());
    }
}
