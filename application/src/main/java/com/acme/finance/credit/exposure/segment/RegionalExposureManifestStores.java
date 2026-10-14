package com.acme.finance.credit.exposure.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalExposureManifestStores {
    private RegionalExposureManifestStores() {}

    public static RegionalExposureManifestStore newMemoryRegionalExposureManifestStore() {
        return new MemoryRegionalExposureManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalExposureManifestStore newCachedRegionalExposureManifestStore(RegionalExposureManifestStore inner, int ttl, Clock clock) {
        return new CachedRegionalExposureManifestStore(
                inner,
                Caches.<RegionalExposureManifest>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<RegionalExposureManifest> findRegionalExposureManifests(RegionalExposureManifestStore store, RegionalExposureManifestQuery query) {
        return query.apply(store.list());
    }
}
