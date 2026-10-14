package com.acme.finance.cashmgmt.forecast.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastManifestStores {
    private ForecastManifestStores() {}

    public static ForecastManifestStore newMemoryForecastManifestStore() {
        return new MemoryForecastManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastManifestStore newCachedForecastManifestStore(ForecastManifestStore inner, int ttl, Clock clock) {
        return new CachedForecastManifestStore(inner, Caches.<ForecastManifest>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ForecastManifest> findForecastManifests(ForecastManifestStore store, ForecastManifestQuery query) {
        return query.apply(store.list());
    }
}
