package com.acme.finance.credit.exposure.exposurebundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackExposureMappingStores {
    private FallbackExposureMappingStores() {}

    public static FallbackExposureMappingStore newMemoryFallbackExposureMappingStore() {
        return new MemoryFallbackExposureMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackExposureMappingStore newCachedFallbackExposureMappingStore(FallbackExposureMappingStore inner, int ttl, Clock clock) {
        return new CachedFallbackExposureMappingStore(
                inner,
                Caches.<FallbackExposureMapping>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<FallbackExposureMapping> findFallbackExposureMappings(FallbackExposureMappingStore store, FallbackExposureMappingQuery query) {
        return query.apply(store.list());
    }
}
