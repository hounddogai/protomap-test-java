package com.acme.finance.taxops.nexus.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingNexusManifestStores {
    private PendingNexusManifestStores() {}

    public static PendingNexusManifestStore newMemoryPendingNexusManifestStore() {
        return new MemoryPendingNexusManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingNexusManifestStore newCachedPendingNexusManifestStore(PendingNexusManifestStore inner, int ttl, Clock clock) {
        return new CachedPendingNexusManifestStore(
                inner,
                Caches.<PendingNexusManifest>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PendingNexusManifest> findPendingNexusManifests(PendingNexusManifestStore store, PendingNexusManifestQuery query) {
        return query.apply(store.list());
    }
}
