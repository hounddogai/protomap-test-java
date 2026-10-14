package com.acme.finance.regreport.statutoryreturn.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StatutoryReturnMetricStores {
    private StatutoryReturnMetricStores() {}

    public static StatutoryReturnMetricStore newMemoryStatutoryReturnMetricStore() {
        return new MemoryStatutoryReturnMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static StatutoryReturnMetricStore newCachedStatutoryReturnMetricStore(StatutoryReturnMetricStore inner, int ttl, Clock clock) {
        return new CachedStatutoryReturnMetricStore(
                inner,
                Caches.<StatutoryReturnMetric>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<StatutoryReturnMetric> findStatutoryReturnMetrics(StatutoryReturnMetricStore store, StatutoryReturnMetricQuery query) {
        return query.apply(store.list());
    }
}
