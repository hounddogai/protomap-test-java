package com.acme.finance.cashmgmt.cashposition.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryCashPositionManifestStores {
    private PrimaryCashPositionManifestStores() {}

    public static PrimaryCashPositionManifestStore newMemoryPrimaryCashPositionManifestStore() {
        return new MemoryPrimaryCashPositionManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryCashPositionManifestStore newCachedPrimaryCashPositionManifestStore(PrimaryCashPositionManifestStore inner, int ttl, Clock clock) {
        return new CachedPrimaryCashPositionManifestStore(
                inner,
                Caches.<PrimaryCashPositionManifest>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryCashPositionManifest> findPrimaryCashPositionManifests(PrimaryCashPositionManifestStore store, PrimaryCashPositionManifestQuery query) {
        return query.apply(store.list());
    }
}
