package com.acme.finance.revrec.schedule.globalschedulebatch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryScheduleBatchStores {
    private PrimaryScheduleBatchStores() {}

    public static PrimaryScheduleBatchStore newMemoryPrimaryScheduleBatchStore() {
        return new MemoryPrimaryScheduleBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryScheduleBatchStore newCachedPrimaryScheduleBatchStore(PrimaryScheduleBatchStore inner, int ttl, Clock clock) {
        return new CachedPrimaryScheduleBatchStore(
                inner,
                Caches.<PrimaryScheduleBatch>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryScheduleBatch> findPrimaryScheduleBatches(PrimaryScheduleBatchStore store, PrimaryScheduleBatchQuery query) {
        return query.apply(store.list());
    }
}
