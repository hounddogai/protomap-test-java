package com.acme.finance.closeops.consolidation.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ConsolidationEstimateStores {
    private ConsolidationEstimateStores() {}

    public static ConsolidationEstimateStore newMemoryConsolidationEstimateStore() {
        return new MemoryConsolidationEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static ConsolidationEstimateStore newCachedConsolidationEstimateStore(ConsolidationEstimateStore inner, int ttl, Clock clock) {
        return new CachedConsolidationEstimateStore(
                inner,
                Caches.<ConsolidationEstimate>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ConsolidationEstimate> findConsolidationEstimates(ConsolidationEstimateStore store, ConsolidationEstimateQuery query) {
        return query.apply(store.list());
    }
}
