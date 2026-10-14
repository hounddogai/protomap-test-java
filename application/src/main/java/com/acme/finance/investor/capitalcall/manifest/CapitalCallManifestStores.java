package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CapitalCallManifestStores {
    private CapitalCallManifestStores() {}

    public static CapitalCallManifestStore newMemoryCapitalCallManifestStore() {
        return new MemoryCapitalCallManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static CapitalCallManifestStore newCachedCapitalCallManifestStore(CapitalCallManifestStore inner, int ttl, Clock clock) {
        return new CachedCapitalCallManifestStore(
                inner,
                Caches.<CapitalCallManifest>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<CapitalCallManifest> findCapitalCallManifests(CapitalCallManifestStore store, CapitalCallManifestQuery query) {
        return query.apply(store.list());
    }
}
