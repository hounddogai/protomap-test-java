package com.acme.finance.credit.covenant.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CovenantRollupStores {
    private CovenantRollupStores() {}

    public static CovenantRollupStore newMemoryCovenantRollupStore() {
        return new MemoryCovenantRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static CovenantRollupStore newCachedCovenantRollupStore(CovenantRollupStore inner, int ttl, Clock clock) {
        return new CachedCovenantRollupStore(inner, Caches.<CovenantRollup>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<CovenantRollup> findCovenantRollups(CovenantRollupStore store, CovenantRollupQuery query) {
        return query.apply(store.list());
    }
}
