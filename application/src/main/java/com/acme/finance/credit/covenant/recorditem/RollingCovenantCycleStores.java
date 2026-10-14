package com.acme.finance.credit.covenant.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingCovenantCycleStores {
    private RollingCovenantCycleStores() {}

    public static RollingCovenantCycleStore newMemoryRollingCovenantCycleStore() {
        return new MemoryRollingCovenantCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingCovenantCycleStore newCachedRollingCovenantCycleStore(RollingCovenantCycleStore inner, int ttl, Clock clock) {
        return new CachedRollingCovenantCycleStore(
                inner,
                Caches.<RollingCovenantCycle>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RollingCovenantCycle> findRollingCovenantCycles(RollingCovenantCycleStore store, RollingCovenantCycleQuery query) {
        return query.apply(store.list());
    }
}
