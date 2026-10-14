package com.acme.finance.revrec.schedule.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduleSummaryStores {
    private ScheduleSummaryStores() {}

    public static ScheduleSummaryStore newMemoryScheduleSummaryStore() {
        return new MemoryScheduleSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduleSummaryStore newCachedScheduleSummaryStore(ScheduleSummaryStore inner, int ttl, Clock clock) {
        return new CachedScheduleSummaryStore(inner, Caches.<ScheduleSummary>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ScheduleSummary> findScheduleSummaries(ScheduleSummaryStore store, ScheduleSummaryQuery query) {
        return query.apply(store.list());
    }
}
