package com.acme.finance.leasing.amortization.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AmortizationAssignmentStores {
    private AmortizationAssignmentStores() {}

    public static AmortizationAssignmentStore newMemoryAmortizationAssignmentStore() {
        return new MemoryAmortizationAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static AmortizationAssignmentStore newCachedAmortizationAssignmentStore(AmortizationAssignmentStore inner, int ttl, Clock clock) {
        return new CachedAmortizationAssignmentStore(
                inner,
                Caches.<AmortizationAssignment>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<AmortizationAssignment> findAmortizationAssignments(AmortizationAssignmentStore store, AmortizationAssignmentQuery query) {
        return query.apply(store.list());
    }
}
