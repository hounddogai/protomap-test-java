package com.acme.finance.closeops.consolidation.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ConsolidationMetricStores {
    private ConsolidationMetricStores() {}

    public static ConsolidationMetricStore newMemoryConsolidationMetricStore() {
        return new MemoryConsolidationMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static ConsolidationMetricStore newCachedConsolidationMetricStore(ConsolidationMetricStore inner, int ttl, Clock clock) {
        return new CachedConsolidationMetricStore(
                inner,
                Caches.<ConsolidationMetric>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ConsolidationMetric> findConsolidationMetrics(ConsolidationMetricStore store, ConsolidationMetricQuery query) {
        return query.apply(store.list());
    }
}
