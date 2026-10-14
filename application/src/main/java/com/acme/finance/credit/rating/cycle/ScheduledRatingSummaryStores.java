package com.acme.finance.credit.rating.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledRatingSummaryStores {
    private ScheduledRatingSummaryStores() {}

    public static ScheduledRatingSummaryStore newMemoryScheduledRatingSummaryStore() {
        return new MemoryScheduledRatingSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledRatingSummaryStore newCachedScheduledRatingSummaryStore(ScheduledRatingSummaryStore inner, int ttl, Clock clock) {
        return new CachedScheduledRatingSummaryStore(
                inner,
                Caches.<ScheduledRatingSummary>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledRatingSummary> findScheduledRatingSummaries(ScheduledRatingSummaryStore store, ScheduledRatingSummaryQuery query) {
        return query.apply(store.list());
    }
}
