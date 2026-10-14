package com.acme.finance.taxops.nexus.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NexusMappingStores {
    private NexusMappingStores() {}

    public static NexusMappingStore newMemoryNexusMappingStore() {
        return new MemoryNexusMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static NexusMappingStore newCachedNexusMappingStore(NexusMappingStore inner, int ttl, Clock clock) {
        return new CachedNexusMappingStore(inner, Caches.<NexusMapping>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<NexusMapping> findNexusMappings(NexusMappingStore store, NexusMappingQuery query) {
        return query.apply(store.list());
    }
}
