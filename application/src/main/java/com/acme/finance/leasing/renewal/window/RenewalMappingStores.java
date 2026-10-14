package com.acme.finance.leasing.renewal.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RenewalMappingStores {
    private RenewalMappingStores() {}

    public static RenewalMappingStore newMemoryRenewalMappingStore() {
        return new MemoryRenewalMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static RenewalMappingStore newCachedRenewalMappingStore(RenewalMappingStore inner, int ttl, Clock clock) {
        return new CachedRenewalMappingStore(inner, Caches.<RenewalMapping>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<RenewalMapping> findRenewalMappings(RenewalMappingStore store, RenewalMappingQuery query) {
        return query.apply(store.list());
    }
}
