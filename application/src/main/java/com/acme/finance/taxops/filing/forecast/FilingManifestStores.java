package com.acme.finance.taxops.filing.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingManifestStores {
    private FilingManifestStores() {}

    public static FilingManifestStore newMemoryFilingManifestStore() {
        return new MemoryFilingManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingManifestStore newCachedFilingManifestStore(FilingManifestStore inner, int ttl, Clock clock) {
        return new CachedFilingManifestStore(inner, Caches.<FilingManifest>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<FilingManifest> findFilingManifests(FilingManifestStore store, FilingManifestQuery query) {
        return query.apply(store.list());
    }
}
