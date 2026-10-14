package com.acme.finance.investor.distribution.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictDistributionSummaryStores {
    private StrictDistributionSummaryStores() {}

    public static StrictDistributionSummaryStore newMemoryStrictDistributionSummaryStore() {
        return new MemoryStrictDistributionSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictDistributionSummaryStore newCachedStrictDistributionSummaryStore(StrictDistributionSummaryStore inner, int ttl, Clock clock) {
        return new CachedStrictDistributionSummaryStore(
                inner,
                Caches.<StrictDistributionSummary>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<StrictDistributionSummary> findStrictDistributionSummaries(StrictDistributionSummaryStore store, StrictDistributionSummaryQuery query) {
        return query.apply(store.list());
    }
}
