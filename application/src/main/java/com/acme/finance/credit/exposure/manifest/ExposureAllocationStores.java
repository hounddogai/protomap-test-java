package com.acme.finance.credit.exposure.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ExposureAllocationStores {
    private ExposureAllocationStores() {}

    public static ExposureAllocationStore newMemoryExposureAllocationStore() {
        return new MemoryExposureAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static ExposureAllocationStore newCachedExposureAllocationStore(ExposureAllocationStore inner, int ttl, Clock clock) {
        return new CachedExposureAllocationStore(inner, Caches.<ExposureAllocation>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ExposureAllocation> findExposureAllocations(ExposureAllocationStore store, ExposureAllocationQuery query) {
        return query.apply(store.list());
    }
}
