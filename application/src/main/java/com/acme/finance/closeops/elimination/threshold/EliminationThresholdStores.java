package com.acme.finance.closeops.elimination.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class EliminationThresholdStores {
    private EliminationThresholdStores() {}

    public static EliminationThresholdStore newMemoryEliminationThresholdStore() {
        return new MemoryEliminationThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static EliminationThresholdStore newCachedEliminationThresholdStore(EliminationThresholdStore inner, int ttl, Clock clock) {
        return new CachedEliminationThresholdStore(
                inner,
                Caches.<EliminationThreshold>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<EliminationThreshold> findEliminationThresholds(EliminationThresholdStore store, EliminationThresholdQuery query) {
        return query.apply(store.list());
    }
}
