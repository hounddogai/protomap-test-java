package com.acme.finance.fpna.driver.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingDriverManifestStores {
    private PendingDriverManifestStores() {}

    public static PendingDriverManifestStore newMemoryPendingDriverManifestStore() {
        return new MemoryPendingDriverManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingDriverManifestStore newCachedPendingDriverManifestStore(PendingDriverManifestStore inner, int ttl, Clock clock) {
        return new CachedPendingDriverManifestStore(
                inner,
                Caches.<PendingDriverManifest>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PendingDriverManifest> findPendingDriverManifests(PendingDriverManifestStore store, PendingDriverManifestQuery query) {
        return query.apply(store.list());
    }
}
