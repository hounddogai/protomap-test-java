package com.acme.finance.revrec.deferral.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledDeferralAssignmentStores {
    private ScheduledDeferralAssignmentStores() {}

    public static ScheduledDeferralAssignmentStore newMemoryScheduledDeferralAssignmentStore() {
        return new MemoryScheduledDeferralAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledDeferralAssignmentStore newCachedScheduledDeferralAssignmentStore(ScheduledDeferralAssignmentStore inner, int ttl, Clock clock) {
        return new CachedScheduledDeferralAssignmentStore(
                inner,
                Caches.<ScheduledDeferralAssignment>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledDeferralAssignment> findScheduledDeferralAssignments(ScheduledDeferralAssignmentStore store, ScheduledDeferralAssignmentQuery query) {
        return query.apply(store.list());
    }
}
