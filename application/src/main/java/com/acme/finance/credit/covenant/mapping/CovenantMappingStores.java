package com.acme.finance.credit.covenant.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CovenantMappingStores {
    private CovenantMappingStores() {}

    public static CovenantMappingStore newMemoryCovenantMappingStore() {
        return new MemoryCovenantMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static CovenantMappingStore newCachedCovenantMappingStore(CovenantMappingStore inner, int ttl, Clock clock) {
        return new CachedCovenantMappingStore(inner, Caches.<CovenantMapping>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<CovenantMapping> findCovenantMappings(CovenantMappingStore store, CovenantMappingQuery query) {
        return query.apply(store.list());
    }
}
