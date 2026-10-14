package com.acme.finance.regreport.statutoryreturn.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StatutoryReturnMappingStores {
    private StatutoryReturnMappingStores() {}

    public static StatutoryReturnMappingStore newMemoryStatutoryReturnMappingStore() {
        return new MemoryStatutoryReturnMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static StatutoryReturnMappingStore newCachedStatutoryReturnMappingStore(StatutoryReturnMappingStore inner, int ttl, Clock clock) {
        return new CachedStatutoryReturnMappingStore(
                inner,
                Caches.<StatutoryReturnMapping>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<StatutoryReturnMapping> findStatutoryReturnMappings(StatutoryReturnMappingStore store, StatutoryReturnMappingQuery query) {
        return query.apply(store.list());
    }
}
