package com.acme.finance.closeops.elimination.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackEliminationCycleStores {
    private FallbackEliminationCycleStores() {}

    public static FallbackEliminationCycleStore newMemoryFallbackEliminationCycleStore() {
        return new MemoryFallbackEliminationCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackEliminationCycleStore newCachedFallbackEliminationCycleStore(FallbackEliminationCycleStore inner, int ttl, Clock clock) {
        return new CachedFallbackEliminationCycleStore(
                inner,
                Caches.<FallbackEliminationCycle>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<FallbackEliminationCycle> findFallbackEliminationCycles(FallbackEliminationCycleStore store, FallbackEliminationCycleQuery query) {
        return query.apply(store.list());
    }
}
