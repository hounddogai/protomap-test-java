package com.acme.finance.credit.rating.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveRatingMappingStores {
    private AdaptiveRatingMappingStores() {}

    public static AdaptiveRatingMappingStore newMemoryAdaptiveRatingMappingStore() {
        return new MemoryAdaptiveRatingMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveRatingMappingStore newCachedAdaptiveRatingMappingStore(AdaptiveRatingMappingStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveRatingMappingStore(
                inner,
                Caches.<AdaptiveRatingMapping>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveRatingMapping> findAdaptiveRatingMappings(AdaptiveRatingMappingStore store, AdaptiveRatingMappingQuery query) {
        return query.apply(store.list());
    }
}
