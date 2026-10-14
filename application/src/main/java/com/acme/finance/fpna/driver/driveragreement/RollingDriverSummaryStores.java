package com.acme.finance.fpna.driver.driveragreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingDriverSummaryStores {
    private RollingDriverSummaryStores() {}

    public static RollingDriverSummaryStore newMemoryRollingDriverSummaryStore() {
        return new MemoryRollingDriverSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingDriverSummaryStore newCachedRollingDriverSummaryStore(RollingDriverSummaryStore inner, int ttl, Clock clock) {
        return new CachedRollingDriverSummaryStore(
                inner,
                Caches.<RollingDriverSummary>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<RollingDriverSummary> findRollingDriverSummaries(RollingDriverSummaryStore store, RollingDriverSummaryQuery query) {
        return query.apply(store.list());
    }
}
