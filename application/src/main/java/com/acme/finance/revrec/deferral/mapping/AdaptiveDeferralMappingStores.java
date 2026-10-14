package com.acme.finance.revrec.deferral.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveDeferralMappingStores {
    private AdaptiveDeferralMappingStores() {}

    public static AdaptiveDeferralMappingStore newMemoryAdaptiveDeferralMappingStore() {
        return new MemoryAdaptiveDeferralMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveDeferralMappingStore newCachedAdaptiveDeferralMappingStore(AdaptiveDeferralMappingStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveDeferralMappingStore(
                inner,
                Caches.<AdaptiveDeferralMapping>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveDeferralMapping> findAdaptiveDeferralMappings(AdaptiveDeferralMappingStore store, AdaptiveDeferralMappingQuery query) {
        return query.apply(store.list());
    }
}
