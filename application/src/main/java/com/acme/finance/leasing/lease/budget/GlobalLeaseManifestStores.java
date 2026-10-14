package com.acme.finance.leasing.lease.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalLeaseManifestStores {
    private GlobalLeaseManifestStores() {}

    public static GlobalLeaseManifestStore newMemoryGlobalLeaseManifestStore() {
        return new MemoryGlobalLeaseManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalLeaseManifestStore newCachedGlobalLeaseManifestStore(GlobalLeaseManifestStore inner, int ttl, Clock clock) {
        return new CachedGlobalLeaseManifestStore(
                inner,
                Caches.<GlobalLeaseManifest>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<GlobalLeaseManifest> findGlobalLeaseManifests(GlobalLeaseManifestStore store, GlobalLeaseManifestQuery query) {
        return query.apply(store.list());
    }
}
