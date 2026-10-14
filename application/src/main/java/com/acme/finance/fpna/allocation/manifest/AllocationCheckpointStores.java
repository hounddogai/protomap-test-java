package com.acme.finance.fpna.allocation.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationCheckpointStores {
    private AllocationCheckpointStores() {}

    public static AllocationCheckpointStore newMemoryAllocationCheckpointStore() {
        return new MemoryAllocationCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationCheckpointStore newCachedAllocationCheckpointStore(AllocationCheckpointStore inner, int ttl, Clock clock) {
        return new CachedAllocationCheckpointStore(
                inner,
                Caches.<AllocationCheckpoint>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<AllocationCheckpoint> findAllocationCheckpoints(AllocationCheckpointStore store, AllocationCheckpointQuery query) {
        return query.apply(store.list());
    }
}
