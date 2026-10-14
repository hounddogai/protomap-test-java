package com.acme.finance.regreport.statutoryreturn.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalStatutoryReturnMetricStores {
    private GlobalStatutoryReturnMetricStores() {}

    public static GlobalStatutoryReturnMetricStore newMemoryGlobalStatutoryReturnMetricStore() {
        return new MemoryGlobalStatutoryReturnMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalStatutoryReturnMetricStore newCachedGlobalStatutoryReturnMetricStore(GlobalStatutoryReturnMetricStore inner, int ttl, Clock clock) {
        return new CachedGlobalStatutoryReturnMetricStore(
                inner,
                Caches.<GlobalStatutoryReturnMetric>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<GlobalStatutoryReturnMetric> findGlobalStatutoryReturnMetrics(GlobalStatutoryReturnMetricStore store, GlobalStatutoryReturnMetricQuery query) {
        return query.apply(store.list());
    }
}
