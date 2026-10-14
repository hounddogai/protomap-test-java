package com.acme.finance.cashmgmt.sweep.sweepcycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SweepAssignmentStores {
    private SweepAssignmentStores() {}

    public static SweepAssignmentStore newMemorySweepAssignmentStore() {
        return new MemorySweepAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static SweepAssignmentStore newCachedSweepAssignmentStore(SweepAssignmentStore inner, int ttl, Clock clock) {
        return new CachedSweepAssignmentStore(inner, Caches.<SweepAssignment>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<SweepAssignment> findSweepAssignments(SweepAssignmentStore store, SweepAssignmentQuery query) {
        return query.apply(store.list());
    }
}
