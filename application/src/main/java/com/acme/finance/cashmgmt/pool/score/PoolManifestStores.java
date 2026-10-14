package com.acme.finance.cashmgmt.pool.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PoolManifestStores {
    private PoolManifestStores() {}

    public static PoolManifestStore newMemoryPoolManifestStore() {
        return new MemoryPoolManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static PoolManifestStore newCachedPoolManifestStore(PoolManifestStore inner, int ttl, Clock clock) {
        return new CachedPoolManifestStore(inner, Caches.<PoolManifest>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<PoolManifest> findPoolManifests(PoolManifestStore store, PoolManifestQuery query) {
        return query.apply(store.list());
    }
}
