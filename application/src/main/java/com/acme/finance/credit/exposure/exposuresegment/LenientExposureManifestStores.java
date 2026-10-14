package com.acme.finance.credit.exposure.exposuresegment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientExposureManifestStores {
    private LenientExposureManifestStores() {}

    public static LenientExposureManifestStore newMemoryLenientExposureManifestStore() {
        return new MemoryLenientExposureManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientExposureManifestStore newCachedLenientExposureManifestStore(LenientExposureManifestStore inner, int ttl, Clock clock) {
        return new CachedLenientExposureManifestStore(
                inner,
                Caches.<LenientExposureManifest>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<LenientExposureManifest> findLenientExposureManifests(LenientExposureManifestStore store, LenientExposureManifestQuery query) {
        return query.apply(store.list());
    }
}
