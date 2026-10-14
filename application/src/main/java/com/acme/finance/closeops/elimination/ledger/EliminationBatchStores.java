package com.acme.finance.closeops.elimination.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class EliminationBatchStores {
    private EliminationBatchStores() {}

    public static EliminationBatchStore newMemoryEliminationBatchStore() {
        return new MemoryEliminationBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static EliminationBatchStore newCachedEliminationBatchStore(EliminationBatchStore inner, int ttl, Clock clock) {
        return new CachedEliminationBatchStore(inner, Caches.<EliminationBatch>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<EliminationBatch> findEliminationBatches(EliminationBatchStore store, EliminationBatchQuery query) {
        return query.apply(store.list());
    }
}
