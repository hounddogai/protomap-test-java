package com.acme.finance.closeops.elimination.eliminationcycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingEliminationRollupStores {
    private RollingEliminationRollupStores() {}

    public static RollingEliminationRollupStore newMemoryRollingEliminationRollupStore() {
        return new MemoryRollingEliminationRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingEliminationRollupStore newCachedRollingEliminationRollupStore(RollingEliminationRollupStore inner, int ttl, Clock clock) {
        return new CachedRollingEliminationRollupStore(
                inner,
                Caches.<RollingEliminationRollup>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<RollingEliminationRollup> findRollingEliminationRollups(RollingEliminationRollupStore store, RollingEliminationRollupQuery query) {
        return query.apply(store.list());
    }
}
