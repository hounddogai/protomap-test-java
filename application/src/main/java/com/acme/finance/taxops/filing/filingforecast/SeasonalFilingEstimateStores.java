package com.acme.finance.taxops.filing.filingforecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalFilingEstimateStores {
    private SeasonalFilingEstimateStores() {}

    public static SeasonalFilingEstimateStore newMemorySeasonalFilingEstimateStore() {
        return new MemorySeasonalFilingEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalFilingEstimateStore newCachedSeasonalFilingEstimateStore(SeasonalFilingEstimateStore inner, int ttl, Clock clock) {
        return new CachedSeasonalFilingEstimateStore(
                inner,
                Caches.<SeasonalFilingEstimate>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalFilingEstimate> findSeasonalFilingEstimates(SeasonalFilingEstimateStore store, SeasonalFilingEstimateQuery query) {
        return query.apply(store.list());
    }
}
