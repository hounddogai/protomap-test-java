package com.acme.finance.investor.capitalcall.callestimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingCapitalCallEstimateStores {
    private PendingCapitalCallEstimateStores() {}

    public static PendingCapitalCallEstimateStore newMemoryPendingCapitalCallEstimateStore() {
        return new MemoryPendingCapitalCallEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingCapitalCallEstimateStore newCachedPendingCapitalCallEstimateStore(PendingCapitalCallEstimateStore inner, int ttl, Clock clock) {
        return new CachedPendingCapitalCallEstimateStore(
                inner,
                Caches.<PendingCapitalCallEstimate>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PendingCapitalCallEstimate> findPendingCapitalCallEstimates(PendingCapitalCallEstimateStore store, PendingCapitalCallEstimateQuery query) {
        return query.apply(store.list());
    }
}
