package com.acme.finance.closeops.periodclose.closewindow;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalPeriodCloseMappingStores {
    private GlobalPeriodCloseMappingStores() {}

    public static GlobalPeriodCloseMappingStore newMemoryGlobalPeriodCloseMappingStore() {
        return new MemoryGlobalPeriodCloseMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalPeriodCloseMappingStore newCachedGlobalPeriodCloseMappingStore(GlobalPeriodCloseMappingStore inner, int ttl, Clock clock) {
        return new CachedGlobalPeriodCloseMappingStore(
                inner,
                Caches.<GlobalPeriodCloseMapping>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<GlobalPeriodCloseMapping> findGlobalPeriodCloseMappings(GlobalPeriodCloseMappingStore store, GlobalPeriodCloseMappingQuery query) {
        return query.apply(store.list());
    }
}
