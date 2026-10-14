package com.acme.finance.leasing.lease.exception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryLeaseManifestStores {
    private PrimaryLeaseManifestStores() {}

    public static PrimaryLeaseManifestStore newMemoryPrimaryLeaseManifestStore() {
        return new MemoryPrimaryLeaseManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryLeaseManifestStore newCachedPrimaryLeaseManifestStore(PrimaryLeaseManifestStore inner, int ttl, Clock clock) {
        return new CachedPrimaryLeaseManifestStore(
                inner,
                Caches.<PrimaryLeaseManifest>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryLeaseManifest> findPrimaryLeaseManifests(PrimaryLeaseManifestStore store, PrimaryLeaseManifestQuery query) {
        return query.apply(store.list());
    }
}
