package com.acme.finance.closeops.periodclose.closewindow;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictPeriodCloseBatchStores {
    private StrictPeriodCloseBatchStores() {}

    public static StrictPeriodCloseBatchStore newMemoryStrictPeriodCloseBatchStore() {
        return new MemoryStrictPeriodCloseBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictPeriodCloseBatchStore newCachedStrictPeriodCloseBatchStore(StrictPeriodCloseBatchStore inner, int ttl, Clock clock) {
        return new CachedStrictPeriodCloseBatchStore(
                inner,
                Caches.<StrictPeriodCloseBatch>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<StrictPeriodCloseBatch> findStrictPeriodCloseBatches(StrictPeriodCloseBatchStore store, StrictPeriodCloseBatchQuery query) {
        return query.apply(store.list());
    }
}
