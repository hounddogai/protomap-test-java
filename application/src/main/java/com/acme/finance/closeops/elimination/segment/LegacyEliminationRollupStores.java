package com.acme.finance.closeops.elimination.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyEliminationRollupStores {
    private LegacyEliminationRollupStores() {}

    public static LegacyEliminationRollupStore newMemoryLegacyEliminationRollupStore() {
        return new MemoryLegacyEliminationRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyEliminationRollupStore newCachedLegacyEliminationRollupStore(LegacyEliminationRollupStore inner, int ttl, Clock clock) {
        return new CachedLegacyEliminationRollupStore(
                inner,
                Caches.<LegacyEliminationRollup>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<LegacyEliminationRollup> findLegacyEliminationRollups(LegacyEliminationRollupStore store, LegacyEliminationRollupQuery query) {
        return query.apply(store.list());
    }
}
