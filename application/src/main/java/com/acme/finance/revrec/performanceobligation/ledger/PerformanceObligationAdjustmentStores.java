package com.acme.finance.revrec.performanceobligation.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PerformanceObligationAdjustmentStores {
    private PerformanceObligationAdjustmentStores() {}

    public static PerformanceObligationAdjustmentStore newMemoryPerformanceObligationAdjustmentStore() {
        return new MemoryPerformanceObligationAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static PerformanceObligationAdjustmentStore newCachedPerformanceObligationAdjustmentStore(PerformanceObligationAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedPerformanceObligationAdjustmentStore(
                inner,
                Caches.<PerformanceObligationAdjustment>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PerformanceObligationAdjustment> findPerformanceObligationAdjustments(PerformanceObligationAdjustmentStore store, PerformanceObligationAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
