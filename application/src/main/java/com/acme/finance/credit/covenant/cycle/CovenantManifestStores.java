package com.acme.finance.credit.covenant.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CovenantManifestStores {
    private CovenantManifestStores() {}

    public static CovenantManifestStore newMemoryCovenantManifestStore() {
        return new MemoryCovenantManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static CovenantManifestStore newCachedCovenantManifestStore(CovenantManifestStore inner, int ttl, Clock clock) {
        return new CachedCovenantManifestStore(inner, Caches.<CovenantManifest>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<CovenantManifest> findCovenantManifests(CovenantManifestStore store, CovenantManifestQuery query) {
        return query.apply(store.list());
    }
}
