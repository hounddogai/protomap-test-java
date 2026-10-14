package com.acme.finance.investor.allocation.allocationitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingAllocationForecastStores {
    private PendingAllocationForecastStores() {}

    public static PendingAllocationForecastStore newMemoryPendingAllocationForecastStore() {
        return new MemoryPendingAllocationForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingAllocationForecastStore newCachedPendingAllocationForecastStore(PendingAllocationForecastStore inner, int ttl, Clock clock) {
        return new CachedPendingAllocationForecastStore(
                inner,
                Caches.<PendingAllocationForecast>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PendingAllocationForecast> findPendingAllocationForecasts(PendingAllocationForecastStore store, PendingAllocationForecastQuery query) {
        return query.apply(store.list());
    }
}
