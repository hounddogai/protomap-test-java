package com.acme.finance.taxops.nexus.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalNexusCycleStores {
    private GlobalNexusCycleStores() {}

    public static GlobalNexusCycleStore newMemoryGlobalNexusCycleStore() {
        return new MemoryGlobalNexusCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalNexusCycleStore newCachedGlobalNexusCycleStore(GlobalNexusCycleStore inner, int ttl, Clock clock) {
        return new CachedGlobalNexusCycleStore(inner, Caches.<GlobalNexusCycle>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<GlobalNexusCycle> findGlobalNexusCycles(GlobalNexusCycleStore store, GlobalNexusCycleQuery query) {
        return query.apply(store.list());
    }
}
