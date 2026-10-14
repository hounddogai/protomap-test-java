package com.acme.finance.credit.collateral.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedCollateralManifestStores {
    private CappedCollateralManifestStores() {}

    public static CappedCollateralManifestStore newMemoryCappedCollateralManifestStore() {
        return new MemoryCappedCollateralManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedCollateralManifestStore newCachedCappedCollateralManifestStore(CappedCollateralManifestStore inner, int ttl, Clock clock) {
        return new CachedCappedCollateralManifestStore(
                inner,
                Caches.<CappedCollateralManifest>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<CappedCollateralManifest> findCappedCollateralManifests(CappedCollateralManifestStore store, CappedCollateralManifestQuery query) {
        return query.apply(store.list());
    }
}
