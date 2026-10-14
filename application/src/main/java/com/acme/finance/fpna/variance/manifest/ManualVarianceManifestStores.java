package com.acme.finance.fpna.variance.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualVarianceManifestStores {
    private ManualVarianceManifestStores() {}

    public static ManualVarianceManifestStore newMemoryManualVarianceManifestStore() {
        return new MemoryManualVarianceManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualVarianceManifestStore newCachedManualVarianceManifestStore(ManualVarianceManifestStore inner, int ttl, Clock clock) {
        return new CachedManualVarianceManifestStore(
                inner,
                Caches.<ManualVarianceManifest>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ManualVarianceManifest> findManualVarianceManifests(ManualVarianceManifestStore store, ManualVarianceManifestQuery query) {
        return query.apply(store.list());
    }
}
