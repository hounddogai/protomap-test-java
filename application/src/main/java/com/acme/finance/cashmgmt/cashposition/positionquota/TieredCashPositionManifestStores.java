package com.acme.finance.cashmgmt.cashposition.positionquota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredCashPositionManifestStores {
    private TieredCashPositionManifestStores() {}

    public static TieredCashPositionManifestStore newMemoryTieredCashPositionManifestStore() {
        return new MemoryTieredCashPositionManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredCashPositionManifestStore newCachedTieredCashPositionManifestStore(TieredCashPositionManifestStore inner, int ttl, Clock clock) {
        return new CachedTieredCashPositionManifestStore(
                inner,
                Caches.<TieredCashPositionManifest>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<TieredCashPositionManifest> findTieredCashPositionManifests(TieredCashPositionManifestStore store, TieredCashPositionManifestQuery query) {
        return query.apply(store.list());
    }
}
