package com.acme.finance.credit.creditline.lineassignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveCreditLineMappingStores {
    private AdaptiveCreditLineMappingStores() {}

    public static AdaptiveCreditLineMappingStore newMemoryAdaptiveCreditLineMappingStore() {
        return new MemoryAdaptiveCreditLineMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveCreditLineMappingStore newCachedAdaptiveCreditLineMappingStore(AdaptiveCreditLineMappingStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveCreditLineMappingStore(
                inner,
                Caches.<AdaptiveCreditLineMapping>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveCreditLineMapping> findAdaptiveCreditLineMappings(AdaptiveCreditLineMappingStore store, AdaptiveCreditLineMappingQuery query) {
        return query.apply(store.list());
    }
}
