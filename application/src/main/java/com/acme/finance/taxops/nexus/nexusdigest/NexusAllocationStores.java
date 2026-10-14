package com.acme.finance.taxops.nexus.nexusdigest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NexusAllocationStores {
    private NexusAllocationStores() {}

    public static NexusAllocationStore newMemoryNexusAllocationStore() {
        return new MemoryNexusAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static NexusAllocationStore newCachedNexusAllocationStore(NexusAllocationStore inner, int ttl, Clock clock) {
        return new CachedNexusAllocationStore(inner, Caches.<NexusAllocation>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<NexusAllocation> findNexusAllocations(NexusAllocationStore store, NexusAllocationQuery query) {
        return query.apply(store.list());
    }
}
