package com.acme.finance.investor.capitalcall.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CapitalCallEstimateStores {
    private CapitalCallEstimateStores() {}

    public static CapitalCallEstimateStore newMemoryCapitalCallEstimateStore() {
        return new MemoryCapitalCallEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static CapitalCallEstimateStore newCachedCapitalCallEstimateStore(CapitalCallEstimateStore inner, int ttl, Clock clock) {
        return new CachedCapitalCallEstimateStore(
                inner,
                Caches.<CapitalCallEstimate>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<CapitalCallEstimate> findCapitalCallEstimates(CapitalCallEstimateStore store, CapitalCallEstimateQuery query) {
        return query.apply(store.list());
    }
}
