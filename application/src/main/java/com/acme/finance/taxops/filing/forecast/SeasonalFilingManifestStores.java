package com.acme.finance.taxops.filing.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalFilingManifestStores {
    private SeasonalFilingManifestStores() {}

    public static SeasonalFilingManifestStore newMemorySeasonalFilingManifestStore() {
        return new MemorySeasonalFilingManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalFilingManifestStore newCachedSeasonalFilingManifestStore(SeasonalFilingManifestStore inner, int ttl, Clock clock) {
        return new CachedSeasonalFilingManifestStore(
                inner,
                Caches.<SeasonalFilingManifest>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalFilingManifest> findSeasonalFilingManifests(SeasonalFilingManifestStore store, SeasonalFilingManifestQuery query) {
        return query.apply(store.list());
    }
}
