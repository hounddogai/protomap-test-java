package com.acme.finance.closeops.accrual.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AccrualManifestStores {
    private AccrualManifestStores() {}

    public static AccrualManifestStore newMemoryAccrualManifestStore() {
        return new MemoryAccrualManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static AccrualManifestStore newCachedAccrualManifestStore(AccrualManifestStore inner, int ttl, Clock clock) {
        return new CachedAccrualManifestStore(inner, Caches.<AccrualManifest>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<AccrualManifest> findAccrualManifests(AccrualManifestStore store, AccrualManifestQuery query) {
        return query.apply(store.list());
    }
}
