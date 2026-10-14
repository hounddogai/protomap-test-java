package com.acme.finance.taxops.withholding.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveWithholdingManifestStores {
    private AdaptiveWithholdingManifestStores() {}

    public static AdaptiveWithholdingManifestStore newMemoryAdaptiveWithholdingManifestStore() {
        return new MemoryAdaptiveWithholdingManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveWithholdingManifestStore newCachedAdaptiveWithholdingManifestStore(AdaptiveWithholdingManifestStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveWithholdingManifestStore(
                inner,
                Caches.<AdaptiveWithholdingManifest>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveWithholdingManifest> findAdaptiveWithholdingManifests(AdaptiveWithholdingManifestStore store, AdaptiveWithholdingManifestQuery query) {
        return query.apply(store.list());
    }
}
