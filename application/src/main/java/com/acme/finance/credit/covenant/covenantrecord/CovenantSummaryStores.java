package com.acme.finance.credit.covenant.covenantrecord;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CovenantSummaryStores {
    private CovenantSummaryStores() {}

    public static CovenantSummaryStore newMemoryCovenantSummaryStore() {
        return new MemoryCovenantSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static CovenantSummaryStore newCachedCovenantSummaryStore(CovenantSummaryStore inner, int ttl, Clock clock) {
        return new CachedCovenantSummaryStore(inner, Caches.<CovenantSummary>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<CovenantSummary> findCovenantSummaries(CovenantSummaryStore store, CovenantSummaryQuery query) {
        return query.apply(store.list());
    }
}
