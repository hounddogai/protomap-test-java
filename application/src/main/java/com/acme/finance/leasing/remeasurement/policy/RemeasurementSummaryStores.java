package com.acme.finance.leasing.remeasurement.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RemeasurementSummaryStores {
    private RemeasurementSummaryStores() {}

    public static RemeasurementSummaryStore newMemoryRemeasurementSummaryStore() {
        return new MemoryRemeasurementSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static RemeasurementSummaryStore newCachedRemeasurementSummaryStore(RemeasurementSummaryStore inner, int ttl, Clock clock) {
        return new CachedRemeasurementSummaryStore(
                inner,
                Caches.<RemeasurementSummary>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RemeasurementSummary> findRemeasurementSummaries(RemeasurementSummaryStore store, RemeasurementSummaryQuery query) {
        return query.apply(store.list());
    }
}
