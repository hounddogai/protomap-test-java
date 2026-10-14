package com.acme.finance.investor.distribution.distributionmanifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackDistributionManifestStores {
    private FallbackDistributionManifestStores() {}

    public static FallbackDistributionManifestStore newMemoryFallbackDistributionManifestStore() {
        return new MemoryFallbackDistributionManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackDistributionManifestStore newCachedFallbackDistributionManifestStore(FallbackDistributionManifestStore inner, int ttl, Clock clock) {
        return new CachedFallbackDistributionManifestStore(
                inner,
                Caches.<FallbackDistributionManifest>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<FallbackDistributionManifest> findFallbackDistributionManifests(FallbackDistributionManifestStore store, FallbackDistributionManifestQuery query) {
        return query.apply(store.list());
    }
}
