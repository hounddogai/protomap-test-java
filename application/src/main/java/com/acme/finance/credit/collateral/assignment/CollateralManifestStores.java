package com.acme.finance.credit.collateral.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CollateralManifestStores {
    private CollateralManifestStores() {}

    public static CollateralManifestStore newMemoryCollateralManifestStore() {
        return new MemoryCollateralManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static CollateralManifestStore newCachedCollateralManifestStore(CollateralManifestStore inner, int ttl, Clock clock) {
        return new CachedCollateralManifestStore(inner, Caches.<CollateralManifest>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<CollateralManifest> findCollateralManifests(CollateralManifestStore store, CollateralManifestQuery query) {
        return query.apply(store.list());
    }
}
