package com.acme.finance.credit.creditline.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveCreditLineManifestStores {
    private AdaptiveCreditLineManifestStores() {}

    public static AdaptiveCreditLineManifestStore newMemoryAdaptiveCreditLineManifestStore() {
        return new MemoryAdaptiveCreditLineManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveCreditLineManifestStore newCachedAdaptiveCreditLineManifestStore(AdaptiveCreditLineManifestStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveCreditLineManifestStore(
                inner,
                Caches.<AdaptiveCreditLineManifest>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveCreditLineManifest> findAdaptiveCreditLineManifests(AdaptiveCreditLineManifestStore store, AdaptiveCreditLineManifestQuery query) {
        return query.apply(store.list());
    }
}
