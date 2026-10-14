package com.acme.finance.taxops.nexus.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NexusThresholdStores {
    private NexusThresholdStores() {}

    public static NexusThresholdStore newMemoryNexusThresholdStore() {
        return new MemoryNexusThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static NexusThresholdStore newCachedNexusThresholdStore(NexusThresholdStore inner, int ttl, Clock clock) {
        return new CachedNexusThresholdStore(inner, Caches.<NexusThreshold>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<NexusThreshold> findNexusThresholds(NexusThresholdStore store, NexusThresholdQuery query) {
        return query.apply(store.list());
    }
}
