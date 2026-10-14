package com.acme.finance.leasing.lease.exception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LeaseManifestStores {
    private LeaseManifestStores() {}

    public static LeaseManifestStore newMemoryLeaseManifestStore() {
        return new MemoryLeaseManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static LeaseManifestStore newCachedLeaseManifestStore(LeaseManifestStore inner, int ttl, Clock clock) {
        return new CachedLeaseManifestStore(inner, Caches.<LeaseManifest>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<LeaseManifest> findLeaseManifests(LeaseManifestStore store, LeaseManifestQuery query) {
        return query.apply(store.list());
    }
}
