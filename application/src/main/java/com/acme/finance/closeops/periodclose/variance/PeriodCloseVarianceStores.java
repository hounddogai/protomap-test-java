package com.acme.finance.closeops.periodclose.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PeriodCloseVarianceStores {
    private PeriodCloseVarianceStores() {}

    public static PeriodCloseVarianceStore newMemoryPeriodCloseVarianceStore() {
        return new MemoryPeriodCloseVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static PeriodCloseVarianceStore newCachedPeriodCloseVarianceStore(PeriodCloseVarianceStore inner, int ttl, Clock clock) {
        return new CachedPeriodCloseVarianceStore(inner, Caches.<PeriodCloseVariance>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<PeriodCloseVariance> findPeriodCloseVariances(PeriodCloseVarianceStore store, PeriodCloseVarianceQuery query) {
        return query.apply(store.list());
    }
}
