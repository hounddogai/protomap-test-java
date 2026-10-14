package com.acme.finance.credit.exposure.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredExposureAllocationStores {
    private TieredExposureAllocationStores() {}

    public static TieredExposureAllocationStore newMemoryTieredExposureAllocationStore() {
        return new MemoryTieredExposureAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredExposureAllocationStore newCachedTieredExposureAllocationStore(TieredExposureAllocationStore inner, int ttl, Clock clock) {
        return new CachedTieredExposureAllocationStore(
                inner,
                Caches.<TieredExposureAllocation>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<TieredExposureAllocation> findTieredExposureAllocations(TieredExposureAllocationStore store, TieredExposureAllocationQuery query) {
        return query.apply(store.list());
    }
}
