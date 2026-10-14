package com.acme.finance.cashmgmt.sweep.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualSweepBatchStores {
    private ManualSweepBatchStores() {}

    public static ManualSweepBatchStore newMemoryManualSweepBatchStore() {
        return new MemoryManualSweepBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualSweepBatchStore newCachedManualSweepBatchStore(ManualSweepBatchStore inner, int ttl, Clock clock) {
        return new CachedManualSweepBatchStore(inner, Caches.<ManualSweepBatch>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ManualSweepBatch> findManualSweepBatches(ManualSweepBatchStore store, ManualSweepBatchQuery query) {
        return query.apply(store.list());
    }
}
