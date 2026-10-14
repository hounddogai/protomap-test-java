package com.acme.finance.closeops.consolidation.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ConsolidationMappingStores {
    private ConsolidationMappingStores() {}

    public static ConsolidationMappingStore newMemoryConsolidationMappingStore() {
        return new MemoryConsolidationMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static ConsolidationMappingStore newCachedConsolidationMappingStore(ConsolidationMappingStore inner, int ttl, Clock clock) {
        return new CachedConsolidationMappingStore(
                inner,
                Caches.<ConsolidationMapping>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ConsolidationMapping> findConsolidationMappings(ConsolidationMappingStore store, ConsolidationMappingQuery query) {
        return query.apply(store.list());
    }
}
