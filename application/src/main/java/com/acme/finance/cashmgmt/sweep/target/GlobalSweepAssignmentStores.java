package com.acme.finance.cashmgmt.sweep.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalSweepAssignmentStores {
    private GlobalSweepAssignmentStores() {}

    public static GlobalSweepAssignmentStore newMemoryGlobalSweepAssignmentStore() {
        return new MemoryGlobalSweepAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalSweepAssignmentStore newCachedGlobalSweepAssignmentStore(GlobalSweepAssignmentStore inner, int ttl, Clock clock) {
        return new CachedGlobalSweepAssignmentStore(
                inner,
                Caches.<GlobalSweepAssignment>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<GlobalSweepAssignment> findGlobalSweepAssignments(GlobalSweepAssignmentStore store, GlobalSweepAssignmentQuery query) {
        return query.apply(store.list());
    }
}
