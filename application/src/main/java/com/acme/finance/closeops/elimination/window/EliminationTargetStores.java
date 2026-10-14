package com.acme.finance.closeops.elimination.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class EliminationTargetStores {
    private EliminationTargetStores() {}

    public static EliminationTargetStore newMemoryEliminationTargetStore() {
        return new MemoryEliminationTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static EliminationTargetStore newCachedEliminationTargetStore(EliminationTargetStore inner, int ttl, Clock clock) {
        return new CachedEliminationTargetStore(inner, Caches.<EliminationTarget>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<EliminationTarget> findEliminationTargets(EliminationTargetStore store, EliminationTargetQuery query) {
        return query.apply(store.list());
    }
}
