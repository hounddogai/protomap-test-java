package com.acme.finance.taxops.nexus.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NexusBatchStores {
    private NexusBatchStores() {}

    public static NexusBatchStore newMemoryNexusBatchStore() {
        return new MemoryNexusBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static NexusBatchStore newCachedNexusBatchStore(NexusBatchStore inner, int ttl, Clock clock) {
        return new CachedNexusBatchStore(inner, Caches.<NexusBatch>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<NexusBatch> findNexusBatches(NexusBatchStore store, NexusBatchQuery query) {
        return query.apply(store.list());
    }
}
