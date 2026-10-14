package com.acme.finance.investor.nav.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NavManifestStores {
    private NavManifestStores() {}

    public static NavManifestStore newMemoryNavManifestStore() {
        return new MemoryNavManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static NavManifestStore newCachedNavManifestStore(NavManifestStore inner, int ttl, Clock clock) {
        return new CachedNavManifestStore(inner, Caches.<NavManifest>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<NavManifest> findNavManifests(NavManifestStore store, NavManifestQuery query) {
        return query.apply(store.list());
    }
}
