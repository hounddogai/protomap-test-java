package com.acme.finance.closeops.elimination.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictEliminationTargetStores {
    private StrictEliminationTargetStores() {}

    public static StrictEliminationTargetStore newMemoryStrictEliminationTargetStore() {
        return new MemoryStrictEliminationTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictEliminationTargetStore newCachedStrictEliminationTargetStore(StrictEliminationTargetStore inner, int ttl, Clock clock) {
        return new CachedStrictEliminationTargetStore(
                inner,
                Caches.<StrictEliminationTarget>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<StrictEliminationTarget> findStrictEliminationTargets(StrictEliminationTargetStore store, StrictEliminationTargetQuery query) {
        return query.apply(store.list());
    }
}
