package com.acme.finance.revrec.schedule.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedScheduleSummaryStores {
    private CappedScheduleSummaryStores() {}

    public static CappedScheduleSummaryStore newMemoryCappedScheduleSummaryStore() {
        return new MemoryCappedScheduleSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedScheduleSummaryStore newCachedCappedScheduleSummaryStore(CappedScheduleSummaryStore inner, int ttl, Clock clock) {
        return new CachedCappedScheduleSummaryStore(
                inner,
                Caches.<CappedScheduleSummary>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<CappedScheduleSummary> findCappedScheduleSummaries(CappedScheduleSummaryStore store, CappedScheduleSummaryQuery query) {
        return query.apply(store.list());
    }
}
