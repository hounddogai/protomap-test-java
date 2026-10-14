package com.acme.finance.regreport.filing.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingMappingStores {
    private FilingMappingStores() {}

    public static FilingMappingStore newMemoryFilingMappingStore() {
        return new MemoryFilingMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingMappingStore newCachedFilingMappingStore(FilingMappingStore inner, int ttl, Clock clock) {
        return new CachedFilingMappingStore(inner, Caches.<FilingMapping>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<FilingMapping> findFilingMappings(FilingMappingStore store, FilingMappingQuery query) {
        return query.apply(store.list());
    }
}
