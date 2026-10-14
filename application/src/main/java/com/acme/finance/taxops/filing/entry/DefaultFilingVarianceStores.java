package com.acme.finance.taxops.filing.entry;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultFilingVarianceStores {
    private DefaultFilingVarianceStores() {}

    public static DefaultFilingVarianceStore newMemoryDefaultFilingVarianceStore() {
        return new MemoryDefaultFilingVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultFilingVarianceStore newCachedDefaultFilingVarianceStore(DefaultFilingVarianceStore inner, int ttl, Clock clock) {
        return new CachedDefaultFilingVarianceStore(
                inner,
                Caches.<DefaultFilingVariance>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<DefaultFilingVariance> findDefaultFilingVariances(DefaultFilingVarianceStore store, DefaultFilingVarianceQuery query) {
        return query.apply(store.list());
    }
}
