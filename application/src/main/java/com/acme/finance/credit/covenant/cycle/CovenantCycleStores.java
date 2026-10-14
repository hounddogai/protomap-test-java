package com.acme.finance.credit.covenant.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CovenantCycleStores {
    private CovenantCycleStores() {}

    public static CovenantCycleStore newMemoryCovenantCycleStore() {
        return new MemoryCovenantCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static CovenantCycleStore newCachedCovenantCycleStore(CovenantCycleStore inner, int ttl, Clock clock) {
        return new CachedCovenantCycleStore(inner, Caches.<CovenantCycle>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<CovenantCycle> findCovenantCycles(CovenantCycleStore store, CovenantCycleQuery query) {
        return query.apply(store.list());
    }
}
