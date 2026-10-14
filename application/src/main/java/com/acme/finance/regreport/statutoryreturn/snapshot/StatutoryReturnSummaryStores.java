package com.acme.finance.regreport.statutoryreturn.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StatutoryReturnSummaryStores {
    private StatutoryReturnSummaryStores() {}

    public static StatutoryReturnSummaryStore newMemoryStatutoryReturnSummaryStore() {
        return new MemoryStatutoryReturnSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static StatutoryReturnSummaryStore newCachedStatutoryReturnSummaryStore(StatutoryReturnSummaryStore inner, int ttl, Clock clock) {
        return new CachedStatutoryReturnSummaryStore(
                inner,
                Caches.<StatutoryReturnSummary>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<StatutoryReturnSummary> findStatutoryReturnSummaries(StatutoryReturnSummaryStore store, StatutoryReturnSummaryQuery query) {
        return query.apply(store.list());
    }
}
