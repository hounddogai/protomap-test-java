package com.acme.finance.fpna.driver.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DriverSummaryStores {
    private DriverSummaryStores() {}

    public static DriverSummaryStore newMemoryDriverSummaryStore() {
        return new MemoryDriverSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static DriverSummaryStore newCachedDriverSummaryStore(DriverSummaryStore inner, int ttl, Clock clock) {
        return new CachedDriverSummaryStore(inner, Caches.<DriverSummary>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<DriverSummary> findDriverSummaries(DriverSummaryStore store, DriverSummaryQuery query) {
        return query.apply(store.list());
    }
}
