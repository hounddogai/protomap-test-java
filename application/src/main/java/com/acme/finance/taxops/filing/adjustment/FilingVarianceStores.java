package com.acme.finance.taxops.filing.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingVarianceStores {
    private FilingVarianceStores() {}

    public static FilingVarianceStore newMemoryFilingVarianceStore() {
        return new MemoryFilingVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingVarianceStore newCachedFilingVarianceStore(FilingVarianceStore inner, int ttl, Clock clock) {
        return new CachedFilingVarianceStore(inner, Caches.<FilingVariance>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<FilingVariance> findFilingVariances(FilingVarianceStore store, FilingVarianceQuery query) {
        return query.apply(store.list());
    }
}
