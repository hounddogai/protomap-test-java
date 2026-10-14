package com.acme.finance.investor.capitalcall.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalCapitalCallEstimateStores {
    private RegionalCapitalCallEstimateStores() {}

    public static RegionalCapitalCallEstimateStore newMemoryRegionalCapitalCallEstimateStore() {
        return new MemoryRegionalCapitalCallEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalCapitalCallEstimateStore newCachedRegionalCapitalCallEstimateStore(RegionalCapitalCallEstimateStore inner, int ttl, Clock clock) {
        return new CachedRegionalCapitalCallEstimateStore(
                inner,
                Caches.<RegionalCapitalCallEstimate>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<RegionalCapitalCallEstimate> findRegionalCapitalCallEstimates(RegionalCapitalCallEstimateStore store, RegionalCapitalCallEstimateQuery query) {
        return query.apply(store.list());
    }
}
