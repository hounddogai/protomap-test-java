package com.acme.finance.closeops.periodclose.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PeriodCloseMetricStores {
    private PeriodCloseMetricStores() {}

    public static PeriodCloseMetricStore newMemoryPeriodCloseMetricStore() {
        return new MemoryPeriodCloseMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static PeriodCloseMetricStore newCachedPeriodCloseMetricStore(PeriodCloseMetricStore inner, int ttl, Clock clock) {
        return new CachedPeriodCloseMetricStore(inner, Caches.<PeriodCloseMetric>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<PeriodCloseMetric> findPeriodCloseMetrics(PeriodCloseMetricStore store, PeriodCloseMetricQuery query) {
        return query.apply(store.list());
    }
}
