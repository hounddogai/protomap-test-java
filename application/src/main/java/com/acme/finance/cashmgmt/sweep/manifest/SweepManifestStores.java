package com.acme.finance.cashmgmt.sweep.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SweepManifestStores {
    private SweepManifestStores() {}

    public static SweepManifestStore newMemorySweepManifestStore() {
        return new MemorySweepManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static SweepManifestStore newCachedSweepManifestStore(SweepManifestStore inner, int ttl, Clock clock) {
        return new CachedSweepManifestStore(inner, Caches.<SweepManifest>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<SweepManifest> findSweepManifests(SweepManifestStore store, SweepManifestQuery query) {
        return query.apply(store.list());
    }
}
