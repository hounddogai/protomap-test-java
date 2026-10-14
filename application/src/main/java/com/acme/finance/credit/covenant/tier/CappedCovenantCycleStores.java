package com.acme.finance.credit.covenant.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedCovenantCycleStores {
    private CappedCovenantCycleStores() {}

    public static CappedCovenantCycleStore newMemoryCappedCovenantCycleStore() {
        return new MemoryCappedCovenantCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedCovenantCycleStore newCachedCappedCovenantCycleStore(CappedCovenantCycleStore inner, int ttl, Clock clock) {
        return new CachedCappedCovenantCycleStore(
                inner,
                Caches.<CappedCovenantCycle>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<CappedCovenantCycle> findCappedCovenantCycles(CappedCovenantCycleStore store, CappedCovenantCycleQuery query) {
        return query.apply(store.list());
    }
}
