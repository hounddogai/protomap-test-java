package com.acme.finance.investor.distribution.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DistributionManifestStores {
    private DistributionManifestStores() {}

    public static DistributionManifestStore newMemoryDistributionManifestStore() {
        return new MemoryDistributionManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static DistributionManifestStore newCachedDistributionManifestStore(DistributionManifestStore inner, int ttl, Clock clock) {
        return new CachedDistributionManifestStore(
                inner,
                Caches.<DistributionManifest>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<DistributionManifest> findDistributionManifests(DistributionManifestStore store, DistributionManifestQuery query) {
        return query.apply(store.list());
    }
}
