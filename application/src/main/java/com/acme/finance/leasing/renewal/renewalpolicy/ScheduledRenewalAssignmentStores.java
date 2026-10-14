package com.acme.finance.leasing.renewal.renewalpolicy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledRenewalAssignmentStores {
    private ScheduledRenewalAssignmentStores() {}

    public static ScheduledRenewalAssignmentStore newMemoryScheduledRenewalAssignmentStore() {
        return new MemoryScheduledRenewalAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledRenewalAssignmentStore newCachedScheduledRenewalAssignmentStore(ScheduledRenewalAssignmentStore inner, int ttl, Clock clock) {
        return new CachedScheduledRenewalAssignmentStore(
                inner,
                Caches.<ScheduledRenewalAssignment>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledRenewalAssignment> findScheduledRenewalAssignments(ScheduledRenewalAssignmentStore store, ScheduledRenewalAssignmentQuery query) {
        return query.apply(store.list());
    }
}
