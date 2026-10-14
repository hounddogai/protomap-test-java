package com.acme.finance.closeops.periodclose.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PeriodCloseBatchStores {
    private PeriodCloseBatchStores() {}

    public static PeriodCloseBatchStore newMemoryPeriodCloseBatchStore() {
        return new MemoryPeriodCloseBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static PeriodCloseBatchStore newCachedPeriodCloseBatchStore(PeriodCloseBatchStore inner, int ttl, Clock clock) {
        return new CachedPeriodCloseBatchStore(inner, Caches.<PeriodCloseBatch>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<PeriodCloseBatch> findPeriodCloseBatches(PeriodCloseBatchStore store, PeriodCloseBatchQuery query) {
        return query.apply(store.list());
    }
}
