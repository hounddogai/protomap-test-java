package com.acme.finance.closeops.elimination.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class EliminationRollupStores {
    private EliminationRollupStores() {}

    public static EliminationRollupStore newMemoryEliminationRollupStore() {
        return new MemoryEliminationRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static EliminationRollupStore newCachedEliminationRollupStore(EliminationRollupStore inner, int ttl, Clock clock) {
        return new CachedEliminationRollupStore(inner, Caches.<EliminationRollup>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<EliminationRollup> findEliminationRollups(EliminationRollupStore store, EliminationRollupQuery query) {
        return query.apply(store.list());
    }
}
