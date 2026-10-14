package com.acme.finance.cashmgmt.sweep.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SweepBatchStores {
    private SweepBatchStores() {}

    public static SweepBatchStore newMemorySweepBatchStore() {
        return new MemorySweepBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static SweepBatchStore newCachedSweepBatchStore(SweepBatchStore inner, int ttl, Clock clock) {
        return new CachedSweepBatchStore(inner, Caches.<SweepBatch>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<SweepBatch> findSweepBatches(SweepBatchStore store, SweepBatchQuery query) {
        return query.apply(store.list());
    }
}
