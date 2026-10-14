package com.acme.finance.closeops.elimination.eliminationcycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryEliminationCycleStores {
    private PrimaryEliminationCycleStores() {}

    public static PrimaryEliminationCycleStore newMemoryPrimaryEliminationCycleStore() {
        return new MemoryPrimaryEliminationCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryEliminationCycleStore newCachedPrimaryEliminationCycleStore(PrimaryEliminationCycleStore inner, int ttl, Clock clock) {
        return new CachedPrimaryEliminationCycleStore(
                inner,
                Caches.<PrimaryEliminationCycle>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryEliminationCycle> findPrimaryEliminationCycles(PrimaryEliminationCycleStore store, PrimaryEliminationCycleQuery query) {
        return query.apply(store.list());
    }
}
