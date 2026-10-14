package com.acme.finance.closeops.elimination.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledEliminationEstimateStores {
    private ScheduledEliminationEstimateStores() {}

    public static ScheduledEliminationEstimateStore newMemoryScheduledEliminationEstimateStore() {
        return new MemoryScheduledEliminationEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledEliminationEstimateStore newCachedScheduledEliminationEstimateStore(ScheduledEliminationEstimateStore inner, int ttl, Clock clock) {
        return new CachedScheduledEliminationEstimateStore(
                inner,
                Caches.<ScheduledEliminationEstimate>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledEliminationEstimate> findScheduledEliminationEstimates(ScheduledEliminationEstimateStore store, ScheduledEliminationEstimateQuery query) {
        return query.apply(store.list());
    }
}
