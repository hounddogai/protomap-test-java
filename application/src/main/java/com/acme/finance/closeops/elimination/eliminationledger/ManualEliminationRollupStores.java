package com.acme.finance.closeops.elimination.eliminationledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualEliminationRollupStores {
    private ManualEliminationRollupStores() {}

    public static ManualEliminationRollupStore newMemoryManualEliminationRollupStore() {
        return new MemoryManualEliminationRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualEliminationRollupStore newCachedManualEliminationRollupStore(ManualEliminationRollupStore inner, int ttl, Clock clock) {
        return new CachedManualEliminationRollupStore(
                inner,
                Caches.<ManualEliminationRollup>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ManualEliminationRollup> findManualEliminationRollups(ManualEliminationRollupStore store, ManualEliminationRollupQuery query) {
        return query.apply(store.list());
    }
}
