package com.acme.finance.leasing.rightofuse.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledRightOfUseAssignmentStores {
    private ScheduledRightOfUseAssignmentStores() {}

    public static ScheduledRightOfUseAssignmentStore newMemoryScheduledRightOfUseAssignmentStore() {
        return new MemoryScheduledRightOfUseAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledRightOfUseAssignmentStore newCachedScheduledRightOfUseAssignmentStore(ScheduledRightOfUseAssignmentStore inner, int ttl, Clock clock) {
        return new CachedScheduledRightOfUseAssignmentStore(
                inner,
                Caches.<ScheduledRightOfUseAssignment>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledRightOfUseAssignment> findScheduledRightOfUseAssignments(ScheduledRightOfUseAssignmentStore store, ScheduledRightOfUseAssignmentQuery query) {
        return query.apply(store.list());
    }
}
