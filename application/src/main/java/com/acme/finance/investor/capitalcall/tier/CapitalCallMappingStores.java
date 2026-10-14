package com.acme.finance.investor.capitalcall.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CapitalCallMappingStores {
    private CapitalCallMappingStores() {}

    public static CapitalCallMappingStore newMemoryCapitalCallMappingStore() {
        return new MemoryCapitalCallMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static CapitalCallMappingStore newCachedCapitalCallMappingStore(CapitalCallMappingStore inner, int ttl, Clock clock) {
        return new CachedCapitalCallMappingStore(inner, Caches.<CapitalCallMapping>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<CapitalCallMapping> findCapitalCallMappings(CapitalCallMappingStore store, CapitalCallMappingQuery query) {
        return query.apply(store.list());
    }
}
