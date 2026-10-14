package com.acme.finance.credit.exposure.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalExposureMappingStores {
    private GlobalExposureMappingStores() {}

    public static GlobalExposureMappingStore newMemoryGlobalExposureMappingStore() {
        return new MemoryGlobalExposureMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalExposureMappingStore newCachedGlobalExposureMappingStore(GlobalExposureMappingStore inner, int ttl, Clock clock) {
        return new CachedGlobalExposureMappingStore(
                inner,
                Caches.<GlobalExposureMapping>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<GlobalExposureMapping> findGlobalExposureMappings(GlobalExposureMappingStore store, GlobalExposureMappingQuery query) {
        return query.apply(store.list());
    }
}
