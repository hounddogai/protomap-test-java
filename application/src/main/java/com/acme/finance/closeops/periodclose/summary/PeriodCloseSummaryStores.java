package com.acme.finance.closeops.periodclose.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PeriodCloseSummaryStores {
    private PeriodCloseSummaryStores() {}

    public static PeriodCloseSummaryStore newMemoryPeriodCloseSummaryStore() {
        return new MemoryPeriodCloseSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static PeriodCloseSummaryStore newCachedPeriodCloseSummaryStore(PeriodCloseSummaryStore inner, int ttl, Clock clock) {
        return new CachedPeriodCloseSummaryStore(inner, Caches.<PeriodCloseSummary>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<PeriodCloseSummary> findPeriodCloseSummaries(PeriodCloseSummaryStore store, PeriodCloseSummaryQuery query) {
        return query.apply(store.list());
    }
}
