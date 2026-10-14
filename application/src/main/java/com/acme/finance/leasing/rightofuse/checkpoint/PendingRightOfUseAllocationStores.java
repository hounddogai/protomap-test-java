package com.acme.finance.leasing.rightofuse.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingRightOfUseAllocationStores {
    private PendingRightOfUseAllocationStores() {}

    public static PendingRightOfUseAllocationStore newMemoryPendingRightOfUseAllocationStore() {
        return new MemoryPendingRightOfUseAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingRightOfUseAllocationStore newCachedPendingRightOfUseAllocationStore(PendingRightOfUseAllocationStore inner, int ttl, Clock clock) {
        return new CachedPendingRightOfUseAllocationStore(
                inner,
                Caches.<PendingRightOfUseAllocation>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PendingRightOfUseAllocation> findPendingRightOfUseAllocations(PendingRightOfUseAllocationStore store, PendingRightOfUseAllocationQuery query) {
        return query.apply(store.list());
    }
}
