package com.acme.finance.cashmgmt.forecast.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastSegmentStores {
    private ForecastSegmentStores() {}

    public static ForecastSegmentStore newMemoryForecastSegmentStore() {
        return new MemoryForecastSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastSegmentStore newCachedForecastSegmentStore(ForecastSegmentStore inner, int ttl, Clock clock) {
        return new CachedForecastSegmentStore(inner, Caches.<ForecastSegment>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ForecastSegment> findForecastSegments(ForecastSegmentStore store, ForecastSegmentQuery query) {
        return query.apply(store.list());
    }
}
