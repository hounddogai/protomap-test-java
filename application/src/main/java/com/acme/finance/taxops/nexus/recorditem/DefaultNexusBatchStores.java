package com.acme.finance.taxops.nexus.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultNexusBatchStores {
    private DefaultNexusBatchStores() {}

    public static DefaultNexusBatchStore newMemoryDefaultNexusBatchStore() {
        return new MemoryDefaultNexusBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultNexusBatchStore newCachedDefaultNexusBatchStore(DefaultNexusBatchStore inner, int ttl, Clock clock) {
        return new CachedDefaultNexusBatchStore(inner, Caches.<DefaultNexusBatch>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<DefaultNexusBatch> findDefaultNexusBatches(DefaultNexusBatchStore store, DefaultNexusBatchQuery query) {
        return query.apply(store.list());
    }
}
