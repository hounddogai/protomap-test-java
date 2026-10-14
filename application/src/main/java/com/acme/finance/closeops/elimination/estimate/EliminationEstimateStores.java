package com.acme.finance.closeops.elimination.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class EliminationEstimateStores {
    private EliminationEstimateStores() {}

    public static EliminationEstimateStore newMemoryEliminationEstimateStore() {
        return new MemoryEliminationEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static EliminationEstimateStore newCachedEliminationEstimateStore(EliminationEstimateStore inner, int ttl, Clock clock) {
        return new CachedEliminationEstimateStore(
                inner,
                Caches.<EliminationEstimate>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<EliminationEstimate> findEliminationEstimates(EliminationEstimateStore store, EliminationEstimateQuery query) {
        return query.apply(store.list());
    }
}
