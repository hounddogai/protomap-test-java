package com.acme.finance.taxops.nexus.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NexusAdjustmentStores {
    private NexusAdjustmentStores() {}

    public static NexusAdjustmentStore newMemoryNexusAdjustmentStore() {
        return new MemoryNexusAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static NexusAdjustmentStore newCachedNexusAdjustmentStore(NexusAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedNexusAdjustmentStore(inner, Caches.<NexusAdjustment>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<NexusAdjustment> findNexusAdjustments(NexusAdjustmentStore store, NexusAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
