package com.acme.finance.cashmgmt.cashposition.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CashPositionManifestStores {
    private CashPositionManifestStores() {}

    public static CashPositionManifestStore newMemoryCashPositionManifestStore() {
        return new MemoryCashPositionManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static CashPositionManifestStore newCachedCashPositionManifestStore(CashPositionManifestStore inner, int ttl, Clock clock) {
        return new CachedCashPositionManifestStore(
                inner,
                Caches.<CashPositionManifest>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<CashPositionManifest> findCashPositionManifests(CashPositionManifestStore store, CashPositionManifestQuery query) {
        return query.apply(store.list());
    }
}
