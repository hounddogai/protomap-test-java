package com.acme.finance.cashmgmt.forecast.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastOverrideStores {
    private ForecastOverrideStores() {}

    public static ForecastOverrideStore newMemoryForecastOverrideStore() {
        return new MemoryForecastOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastOverrideStore newCachedForecastOverrideStore(ForecastOverrideStore inner, int ttl, Clock clock) {
        return new CachedForecastOverrideStore(inner, Caches.<ForecastOverride>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ForecastOverride> findForecastOverrides(ForecastOverrideStore store, ForecastOverrideQuery query) {
        return query.apply(store.list());
    }
}
