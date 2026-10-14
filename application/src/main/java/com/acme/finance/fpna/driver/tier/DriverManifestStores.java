package com.acme.finance.fpna.driver.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DriverManifestStores {
    private DriverManifestStores() {}

    public static DriverManifestStore newMemoryDriverManifestStore() {
        return new MemoryDriverManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static DriverManifestStore newCachedDriverManifestStore(DriverManifestStore inner, int ttl, Clock clock) {
        return new CachedDriverManifestStore(inner, Caches.<DriverManifest>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<DriverManifest> findDriverManifests(DriverManifestStore store, DriverManifestQuery query) {
        return query.apply(store.list());
    }
}
