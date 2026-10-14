package com.acme.finance.taxops.nexus.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NexusVarianceStores {
    private NexusVarianceStores() {}

    public static NexusVarianceStore newMemoryNexusVarianceStore() {
        return new MemoryNexusVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static NexusVarianceStore newCachedNexusVarianceStore(NexusVarianceStore inner, int ttl, Clock clock) {
        return new CachedNexusVarianceStore(inner, Caches.<NexusVariance>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<NexusVariance> findNexusVariances(NexusVarianceStore store, NexusVarianceQuery query) {
        return query.apply(store.list());
    }
}
