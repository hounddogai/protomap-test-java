package com.acme.finance.fpna.variance.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VarianceAssignmentStores {
    private VarianceAssignmentStores() {}

    public static VarianceAssignmentStore newMemoryVarianceAssignmentStore() {
        return new MemoryVarianceAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static VarianceAssignmentStore newCachedVarianceAssignmentStore(VarianceAssignmentStore inner, int ttl, Clock clock) {
        return new CachedVarianceAssignmentStore(inner, Caches.<VarianceAssignment>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<VarianceAssignment> findVarianceAssignments(VarianceAssignmentStore store, VarianceAssignmentQuery query) {
        return query.apply(store.list());
    }
}
