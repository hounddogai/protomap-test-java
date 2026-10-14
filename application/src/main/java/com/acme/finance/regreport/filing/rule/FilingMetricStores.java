package com.acme.finance.regreport.filing.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingMetricStores {
    private FilingMetricStores() {}

    public static FilingMetricStore newMemoryFilingMetricStore() {
        return new MemoryFilingMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingMetricStore newCachedFilingMetricStore(FilingMetricStore inner, int ttl, Clock clock) {
        return new CachedFilingMetricStore(inner, Caches.<FilingMetric>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<FilingMetric> findFilingMetrics(FilingMetricStore store, FilingMetricQuery query) {
        return query.apply(store.list());
    }
}
