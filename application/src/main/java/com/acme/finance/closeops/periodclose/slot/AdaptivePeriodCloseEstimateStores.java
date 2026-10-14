package com.acme.finance.closeops.periodclose.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptivePeriodCloseEstimateStores {
    private AdaptivePeriodCloseEstimateStores() {}

    public static AdaptivePeriodCloseEstimateStore newMemoryAdaptivePeriodCloseEstimateStore() {
        return new MemoryAdaptivePeriodCloseEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptivePeriodCloseEstimateStore newCachedAdaptivePeriodCloseEstimateStore(AdaptivePeriodCloseEstimateStore inner, int ttl, Clock clock) {
        return new CachedAdaptivePeriodCloseEstimateStore(
                inner,
                Caches.<AdaptivePeriodCloseEstimate>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<AdaptivePeriodCloseEstimate> findAdaptivePeriodCloseEstimates(AdaptivePeriodCloseEstimateStore store, AdaptivePeriodCloseEstimateQuery query) {
        return query.apply(store.list());
    }
}
