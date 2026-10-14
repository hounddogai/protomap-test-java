package com.acme.finance.fpna.variance.variancemanifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackVarianceManifestStores {
    private FallbackVarianceManifestStores() {}

    public static FallbackVarianceManifestStore newMemoryFallbackVarianceManifestStore() {
        return new MemoryFallbackVarianceManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackVarianceManifestStore newCachedFallbackVarianceManifestStore(FallbackVarianceManifestStore inner, int ttl, Clock clock) {
        return new CachedFallbackVarianceManifestStore(
                inner,
                Caches.<FallbackVarianceManifest>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<FallbackVarianceManifest> findFallbackVarianceManifests(FallbackVarianceManifestStore store, FallbackVarianceManifestQuery query) {
        return query.apply(store.list());
    }
}
