package com.acme.finance.investor.capitalcall.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalCapitalCallMappingStores {
    private GlobalCapitalCallMappingStores() {}

    public static GlobalCapitalCallMappingStore newMemoryGlobalCapitalCallMappingStore() {
        return new MemoryGlobalCapitalCallMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalCapitalCallMappingStore newCachedGlobalCapitalCallMappingStore(GlobalCapitalCallMappingStore inner, int ttl, Clock clock) {
        return new CachedGlobalCapitalCallMappingStore(
                inner,
                Caches.<GlobalCapitalCallMapping>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<GlobalCapitalCallMapping> findGlobalCapitalCallMappings(GlobalCapitalCallMappingStore store, GlobalCapitalCallMappingQuery query) {
        return query.apply(store.list());
    }
}
