package com.acme.finance.closeops.elimination.entry;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class EliminationAdjustmentStores {
    private EliminationAdjustmentStores() {}

    public static EliminationAdjustmentStore newMemoryEliminationAdjustmentStore() {
        return new MemoryEliminationAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static EliminationAdjustmentStore newCachedEliminationAdjustmentStore(EliminationAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedEliminationAdjustmentStore(
                inner,
                Caches.<EliminationAdjustment>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<EliminationAdjustment> findEliminationAdjustments(EliminationAdjustmentStore store, EliminationAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
