package com.acme.finance.regreport.statutoryreturn.returndraft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredStatutoryReturnAllocationStores {
    private TieredStatutoryReturnAllocationStores() {}

    public static TieredStatutoryReturnAllocationStore newMemoryTieredStatutoryReturnAllocationStore() {
        return new MemoryTieredStatutoryReturnAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredStatutoryReturnAllocationStore newCachedTieredStatutoryReturnAllocationStore(TieredStatutoryReturnAllocationStore inner, int ttl, Clock clock) {
        return new CachedTieredStatutoryReturnAllocationStore(
                inner,
                Caches.<TieredStatutoryReturnAllocation>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<TieredStatutoryReturnAllocation> findTieredStatutoryReturnAllocations(TieredStatutoryReturnAllocationStore store, TieredStatutoryReturnAllocationQuery query) {
        return query.apply(store.list());
    }
}
