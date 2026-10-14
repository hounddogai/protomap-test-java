package com.acme.finance.fpna.variance.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VarianceManifestStores {
    private VarianceManifestStores() {}

    public static VarianceManifestStore newMemoryVarianceManifestStore() {
        return new MemoryVarianceManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static VarianceManifestStore newCachedVarianceManifestStore(VarianceManifestStore inner, int ttl, Clock clock) {
        return new CachedVarianceManifestStore(inner, Caches.<VarianceManifest>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<VarianceManifest> findVarianceManifests(VarianceManifestStore store, VarianceManifestQuery query) {
        return query.apply(store.list());
    }
}
