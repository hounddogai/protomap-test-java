package com.acme.finance.closeops.periodclose.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PeriodCloseMappingStores {
    private PeriodCloseMappingStores() {}

    public static PeriodCloseMappingStore newMemoryPeriodCloseMappingStore() {
        return new MemoryPeriodCloseMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static PeriodCloseMappingStore newCachedPeriodCloseMappingStore(PeriodCloseMappingStore inner, int ttl, Clock clock) {
        return new CachedPeriodCloseMappingStore(inner, Caches.<PeriodCloseMapping>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<PeriodCloseMapping> findPeriodCloseMappings(PeriodCloseMappingStore store, PeriodCloseMappingQuery query) {
        return query.apply(store.list());
    }
}
