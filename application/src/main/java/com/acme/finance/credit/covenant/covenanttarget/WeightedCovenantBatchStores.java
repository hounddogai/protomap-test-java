package com.acme.finance.credit.covenant.covenanttarget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedCovenantBatchStores {
    private WeightedCovenantBatchStores() {}

    public static WeightedCovenantBatchStore newMemoryWeightedCovenantBatchStore() {
        return new MemoryWeightedCovenantBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedCovenantBatchStore newCachedWeightedCovenantBatchStore(WeightedCovenantBatchStore inner, int ttl, Clock clock) {
        return new CachedWeightedCovenantBatchStore(
                inner,
                Caches.<WeightedCovenantBatch>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<WeightedCovenantBatch> findWeightedCovenantBatches(WeightedCovenantBatchStore store, WeightedCovenantBatchQuery query) {
        return query.apply(store.list());
    }
}
