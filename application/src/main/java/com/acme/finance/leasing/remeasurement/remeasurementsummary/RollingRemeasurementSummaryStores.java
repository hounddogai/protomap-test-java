package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingRemeasurementSummaryStores {
    private RollingRemeasurementSummaryStores() {}

    public static RollingRemeasurementSummaryStore newMemoryRollingRemeasurementSummaryStore() {
        return new MemoryRollingRemeasurementSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingRemeasurementSummaryStore newCachedRollingRemeasurementSummaryStore(RollingRemeasurementSummaryStore inner, int ttl, Clock clock) {
        return new CachedRollingRemeasurementSummaryStore(
                inner,
                Caches.<RollingRemeasurementSummary>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<RollingRemeasurementSummary> findRollingRemeasurementSummaries(RollingRemeasurementSummaryStore store, RollingRemeasurementSummaryQuery query) {
        return query.apply(store.list());
    }
}
