package com.acme.finance.regreport.filing.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalFilingEstimateStores {
    private RegionalFilingEstimateStores() {}

    public static RegionalFilingEstimateStore newMemoryRegionalFilingEstimateStore() {
        return new MemoryRegionalFilingEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalFilingEstimateStore newCachedRegionalFilingEstimateStore(RegionalFilingEstimateStore inner, int ttl, Clock clock) {
        return new CachedRegionalFilingEstimateStore(
                inner,
                Caches.<RegionalFilingEstimate>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<RegionalFilingEstimate> findRegionalFilingEstimates(RegionalFilingEstimateStore store, RegionalFilingEstimateQuery query) {
        return query.apply(store.list());
    }
}
