package com.acme.finance.leasing.amortization.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledAmortizationAssignmentStores {
    private ScheduledAmortizationAssignmentStores() {}

    public static ScheduledAmortizationAssignmentStore newMemoryScheduledAmortizationAssignmentStore() {
        return new MemoryScheduledAmortizationAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledAmortizationAssignmentStore newCachedScheduledAmortizationAssignmentStore(ScheduledAmortizationAssignmentStore inner, int ttl, Clock clock) {
        return new CachedScheduledAmortizationAssignmentStore(
                inner,
                Caches.<ScheduledAmortizationAssignment>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledAmortizationAssignment> findScheduledAmortizationAssignments(ScheduledAmortizationAssignmentStore store, ScheduledAmortizationAssignmentQuery query) {
        return query.apply(store.list());
    }
}
