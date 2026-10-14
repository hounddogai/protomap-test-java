package com.acme.finance.fpna.allocation.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationManifestStores {
    private AllocationManifestStores() {}

    public static AllocationManifestStore newMemoryAllocationManifestStore() {
        return new MemoryAllocationManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationManifestStore newCachedAllocationManifestStore(AllocationManifestStore inner, int ttl, Clock clock) {
        return new CachedAllocationManifestStore(inner, Caches.<AllocationManifest>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<AllocationManifest> findAllocationManifests(AllocationManifestStore store, AllocationManifestQuery query) {
        return query.apply(store.list());
    }
}
