package com.acme.finance.investor.capitalcall.primarycallestimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingCapitalCallEstimateStores {
    private RollingCapitalCallEstimateStores() {}

    public static RollingCapitalCallEstimateStore newMemoryRollingCapitalCallEstimateStore() {
        return new MemoryRollingCapitalCallEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingCapitalCallEstimateStore newCachedRollingCapitalCallEstimateStore(RollingCapitalCallEstimateStore inner, int ttl, Clock clock) {
        return new CachedRollingCapitalCallEstimateStore(
                inner,
                Caches.<RollingCapitalCallEstimate>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<RollingCapitalCallEstimate> findRollingCapitalCallEstimates(RollingCapitalCallEstimateStore store, RollingCapitalCallEstimateQuery query) {
        return query.apply(store.list());
    }
}
