package com.acme.finance.cashmgmt.forecast.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastSummaryStores {
    private ForecastSummaryStores() {}

    public static ForecastSummaryStore newMemoryForecastSummaryStore() {
        return new MemoryForecastSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastSummaryStore newCachedForecastSummaryStore(ForecastSummaryStore inner, int ttl, Clock clock) {
        return new CachedForecastSummaryStore(inner, Caches.<ForecastSummary>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ForecastSummary> findForecastSummaries(ForecastSummaryStore store, ForecastSummaryQuery query) {
        return query.apply(store.list());
    }
}
