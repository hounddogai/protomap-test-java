package com.acme.finance.fpna.driver.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingDriverSummaryStores {
    private PendingDriverSummaryStores() {}

    public static PendingDriverSummaryStore newMemoryPendingDriverSummaryStore() {
        return new MemoryPendingDriverSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingDriverSummaryStore newCachedPendingDriverSummaryStore(PendingDriverSummaryStore inner, int ttl, Clock clock) {
        return new CachedPendingDriverSummaryStore(
                inner,
                Caches.<PendingDriverSummary>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PendingDriverSummary> findPendingDriverSummaries(PendingDriverSummaryStore store, PendingDriverSummaryQuery query) {
        return query.apply(store.list());
    }
}
