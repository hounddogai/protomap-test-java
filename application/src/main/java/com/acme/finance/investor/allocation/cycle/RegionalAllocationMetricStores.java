package com.acme.finance.investor.allocation.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalAllocationMetricStores {
    private RegionalAllocationMetricStores() {}

    public static RegionalAllocationMetricStore newMemoryRegionalAllocationMetricStore() {
        return new MemoryRegionalAllocationMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalAllocationMetricStore newCachedRegionalAllocationMetricStore(RegionalAllocationMetricStore inner, int ttl, Clock clock) {
        return new CachedRegionalAllocationMetricStore(
                inner,
                Caches.<RegionalAllocationMetric>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RegionalAllocationMetric> findRegionalAllocationMetrics(RegionalAllocationMetricStore store, RegionalAllocationMetricQuery query) {
        return query.apply(store.list());
    }
}
