package com.acme.finance.investor.distribution.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalDistributionManifestStores {
    private RegionalDistributionManifestStores() {}

    public static RegionalDistributionManifestStore newMemoryRegionalDistributionManifestStore() {
        return new MemoryRegionalDistributionManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalDistributionManifestStore newCachedRegionalDistributionManifestStore(RegionalDistributionManifestStore inner, int ttl, Clock clock) {
        return new CachedRegionalDistributionManifestStore(
                inner,
                Caches.<RegionalDistributionManifest>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<RegionalDistributionManifest> findRegionalDistributionManifests(RegionalDistributionManifestStore store, RegionalDistributionManifestQuery query) {
        return query.apply(store.list());
    }
}
