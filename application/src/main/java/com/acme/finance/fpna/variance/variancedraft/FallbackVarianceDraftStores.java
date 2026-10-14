package com.acme.finance.fpna.variance.variancedraft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackVarianceDraftStores {
    private FallbackVarianceDraftStores() {}

    public static FallbackVarianceDraftStore newMemoryFallbackVarianceDraftStore() {
        return new MemoryFallbackVarianceDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackVarianceDraftStore newCachedFallbackVarianceDraftStore(FallbackVarianceDraftStore inner, int ttl, Clock clock) {
        return new CachedFallbackVarianceDraftStore(
                inner,
                Caches.<FallbackVarianceDraft>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<FallbackVarianceDraft> findFallbackVarianceDrafts(FallbackVarianceDraftStore store, FallbackVarianceDraftQuery query) {
        return query.apply(store.list());
    }
}
