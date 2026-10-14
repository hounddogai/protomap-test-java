package com.acme.finance.closeops.elimination.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackEliminationBatchStores {
    private FallbackEliminationBatchStores() {}

    public static FallbackEliminationBatchStore newMemoryFallbackEliminationBatchStore() {
        return new MemoryFallbackEliminationBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackEliminationBatchStore newCachedFallbackEliminationBatchStore(FallbackEliminationBatchStore inner, int ttl, Clock clock) {
        return new CachedFallbackEliminationBatchStore(
                inner,
                Caches.<FallbackEliminationBatch>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<FallbackEliminationBatch> findFallbackEliminationBatches(FallbackEliminationBatchStore store, FallbackEliminationBatchQuery query) {
        return query.apply(store.list());
    }
}
