package com.acme.finance.taxops.filing.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingEstimateStores {
    private FilingEstimateStores() {}

    public static FilingEstimateStore newMemoryFilingEstimateStore() {
        return new MemoryFilingEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingEstimateStore newCachedFilingEstimateStore(FilingEstimateStore inner, int ttl, Clock clock) {
        return new CachedFilingEstimateStore(inner, Caches.<FilingEstimate>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<FilingEstimate> findFilingEstimates(FilingEstimateStore store, FilingEstimateQuery query) {
        return query.apply(store.list());
    }
}
