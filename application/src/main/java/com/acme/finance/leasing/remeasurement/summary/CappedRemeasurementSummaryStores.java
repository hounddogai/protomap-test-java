package com.acme.finance.leasing.remeasurement.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedRemeasurementSummaryStores {
    private CappedRemeasurementSummaryStores() {}

    public static CappedRemeasurementSummaryStore newMemoryCappedRemeasurementSummaryStore() {
        return new MemoryCappedRemeasurementSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedRemeasurementSummaryStore newCachedCappedRemeasurementSummaryStore(CappedRemeasurementSummaryStore inner, int ttl, Clock clock) {
        return new CachedCappedRemeasurementSummaryStore(
                inner,
                Caches.<CappedRemeasurementSummary>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<CappedRemeasurementSummary> findCappedRemeasurementSummaries(CappedRemeasurementSummaryStore store, CappedRemeasurementSummaryQuery query) {
        return query.apply(store.list());
    }
}
