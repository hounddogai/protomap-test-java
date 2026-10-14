package com.acme.finance.closeops.accrual.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalAccrualAssignmentStores {
    private GlobalAccrualAssignmentStores() {}

    public static GlobalAccrualAssignmentStore newMemoryGlobalAccrualAssignmentStore() {
        return new MemoryGlobalAccrualAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalAccrualAssignmentStore newCachedGlobalAccrualAssignmentStore(GlobalAccrualAssignmentStore inner, int ttl, Clock clock) {
        return new CachedGlobalAccrualAssignmentStore(
                inner,
                Caches.<GlobalAccrualAssignment>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<GlobalAccrualAssignment> findGlobalAccrualAssignments(GlobalAccrualAssignmentStore store, GlobalAccrualAssignmentQuery query) {
        return query.apply(store.list());
    }
}
