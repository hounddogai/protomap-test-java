package com.acme.finance.revrec.performanceobligation.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledPerformanceObligationAdjustmentStores {
    private ScheduledPerformanceObligationAdjustmentStores() {}

    public static ScheduledPerformanceObligationAdjustmentStore newMemoryScheduledPerformanceObligationAdjustmentStore() {
        return new MemoryScheduledPerformanceObligationAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledPerformanceObligationAdjustmentStore newCachedScheduledPerformanceObligationAdjustmentStore(ScheduledPerformanceObligationAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedScheduledPerformanceObligationAdjustmentStore(
                inner,
                Caches.<ScheduledPerformanceObligationAdjustment>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledPerformanceObligationAdjustment> findScheduledPerformanceObligationAdjustments(ScheduledPerformanceObligationAdjustmentStore store, ScheduledPerformanceObligationAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
