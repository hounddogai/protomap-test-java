package com.acme.finance.closeops.periodclose.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PeriodCloseEstimateStores {
    private PeriodCloseEstimateStores() {}

    public static PeriodCloseEstimateStore newMemoryPeriodCloseEstimateStore() {
        return new MemoryPeriodCloseEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static PeriodCloseEstimateStore newCachedPeriodCloseEstimateStore(PeriodCloseEstimateStore inner, int ttl, Clock clock) {
        return new CachedPeriodCloseEstimateStore(
                inner,
                Caches.<PeriodCloseEstimate>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PeriodCloseEstimate> findPeriodCloseEstimates(PeriodCloseEstimateStore store, PeriodCloseEstimateQuery query) {
        return query.apply(store.list());
    }
}
