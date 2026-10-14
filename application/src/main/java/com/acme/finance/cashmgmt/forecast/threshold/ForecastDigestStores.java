package com.acme.finance.cashmgmt.forecast.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastDigestStores {
    private ForecastDigestStores() {}

    public static ForecastDigestStore newMemoryForecastDigestStore() {
        return new MemoryForecastDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastDigestStore newCachedForecastDigestStore(ForecastDigestStore inner, int ttl, Clock clock) {
        return new CachedForecastDigestStore(inner, Caches.<ForecastDigest>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ForecastDigest> findForecastDigests(ForecastDigestStore store, ForecastDigestQuery query) {
        return query.apply(store.list());
    }
}
