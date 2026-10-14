package com.acme.finance.regreport.statutoryreturn.returndraft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingStatutoryReturnSummaryStores {
    private RollingStatutoryReturnSummaryStores() {}

    public static RollingStatutoryReturnSummaryStore newMemoryRollingStatutoryReturnSummaryStore() {
        return new MemoryRollingStatutoryReturnSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingStatutoryReturnSummaryStore newCachedRollingStatutoryReturnSummaryStore(RollingStatutoryReturnSummaryStore inner, int ttl, Clock clock) {
        return new CachedRollingStatutoryReturnSummaryStore(
                inner,
                Caches.<RollingStatutoryReturnSummary>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RollingStatutoryReturnSummary> findRollingStatutoryReturnSummaries(RollingStatutoryReturnSummaryStore store, RollingStatutoryReturnSummaryQuery query) {
        return query.apply(store.list());
    }
}
