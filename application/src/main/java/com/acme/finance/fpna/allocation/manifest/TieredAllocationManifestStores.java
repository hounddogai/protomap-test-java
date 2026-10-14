package com.acme.finance.fpna.allocation.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredAllocationManifestStores {
    private TieredAllocationManifestStores() {}

    public static TieredAllocationManifestStore newMemoryTieredAllocationManifestStore() {
        return new MemoryTieredAllocationManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredAllocationManifestStore newCachedTieredAllocationManifestStore(TieredAllocationManifestStore inner, int ttl, Clock clock) {
        return new CachedTieredAllocationManifestStore(
                inner,
                Caches.<TieredAllocationManifest>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<TieredAllocationManifest> findTieredAllocationManifests(TieredAllocationManifestStore store, TieredAllocationManifestQuery query) {
        return query.apply(store.list());
    }
}
