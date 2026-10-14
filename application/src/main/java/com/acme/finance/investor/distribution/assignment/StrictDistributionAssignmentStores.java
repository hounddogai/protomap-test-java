package com.acme.finance.investor.distribution.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictDistributionAssignmentStores {
    private StrictDistributionAssignmentStores() {}

    public static StrictDistributionAssignmentStore newMemoryStrictDistributionAssignmentStore() {
        return new MemoryStrictDistributionAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictDistributionAssignmentStore newCachedStrictDistributionAssignmentStore(StrictDistributionAssignmentStore inner, int ttl, Clock clock) {
        return new CachedStrictDistributionAssignmentStore(
                inner,
                Caches.<StrictDistributionAssignment>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<StrictDistributionAssignment> findStrictDistributionAssignments(StrictDistributionAssignmentStore store, StrictDistributionAssignmentQuery query) {
        return query.apply(store.list());
    }
}
