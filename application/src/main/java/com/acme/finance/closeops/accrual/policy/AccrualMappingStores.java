package com.acme.finance.closeops.accrual.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AccrualMappingStores {
    private AccrualMappingStores() {}

    public static AccrualMappingStore newMemoryAccrualMappingStore() {
        return new MemoryAccrualMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static AccrualMappingStore newCachedAccrualMappingStore(AccrualMappingStore inner, int ttl, Clock clock) {
        return new CachedAccrualMappingStore(inner, Caches.<AccrualMapping>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<AccrualMapping> findAccrualMappings(AccrualMappingStore store, AccrualMappingQuery query) {
        return query.apply(store.list());
    }
}
