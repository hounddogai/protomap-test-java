package com.acme.finance.cashmgmt.forecast.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastAllocationStores {
    private ForecastAllocationStores() {}

    public static ForecastAllocationStore newMemoryForecastAllocationStore() {
        return new MemoryForecastAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastAllocationStore newCachedForecastAllocationStore(ForecastAllocationStore inner, int ttl, Clock clock) {
        return new CachedForecastAllocationStore(inner, Caches.<ForecastAllocation>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ForecastAllocation> findForecastAllocations(ForecastAllocationStore store, ForecastAllocationQuery query) {
        return query.apply(store.list());
    }
}
