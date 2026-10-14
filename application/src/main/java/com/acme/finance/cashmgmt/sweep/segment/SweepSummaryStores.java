package com.acme.finance.cashmgmt.sweep.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SweepSummaryStores {
    private SweepSummaryStores() {}

    public static SweepSummaryStore newMemorySweepSummaryStore() {
        return new MemorySweepSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static SweepSummaryStore newCachedSweepSummaryStore(SweepSummaryStore inner, int ttl, Clock clock) {
        return new CachedSweepSummaryStore(inner, Caches.<SweepSummary>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<SweepSummary> findSweepSummaries(SweepSummaryStore store, SweepSummaryQuery query) {
        return query.apply(store.list());
    }
}
