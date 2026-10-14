package com.acme.finance.closeops.consolidation.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveConsolidationEstimateStores {
    private AdaptiveConsolidationEstimateStores() {}

    public static AdaptiveConsolidationEstimateStore newMemoryAdaptiveConsolidationEstimateStore() {
        return new MemoryAdaptiveConsolidationEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveConsolidationEstimateStore newCachedAdaptiveConsolidationEstimateStore(AdaptiveConsolidationEstimateStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveConsolidationEstimateStore(
                inner,
                Caches.<AdaptiveConsolidationEstimate>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveConsolidationEstimate> findAdaptiveConsolidationEstimates(AdaptiveConsolidationEstimateStore store, AdaptiveConsolidationEstimateQuery query) {
        return query.apply(store.list());
    }
}
