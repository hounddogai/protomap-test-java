package com.acme.finance.credit.limitbreach.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LimitBreachAssignmentStores {
    private LimitBreachAssignmentStores() {}

    public static LimitBreachAssignmentStore newMemoryLimitBreachAssignmentStore() {
        return new MemoryLimitBreachAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static LimitBreachAssignmentStore newCachedLimitBreachAssignmentStore(LimitBreachAssignmentStore inner, int ttl, Clock clock) {
        return new CachedLimitBreachAssignmentStore(
                inner,
                Caches.<LimitBreachAssignment>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<LimitBreachAssignment> findLimitBreachAssignments(LimitBreachAssignmentStore store, LimitBreachAssignmentQuery query) {
        return query.apply(store.list());
    }
}
