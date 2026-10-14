package com.acme.finance.cashmgmt.forecast.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastRollupStores {
    private ForecastRollupStores() {}

    public static ForecastRollupStore newMemoryForecastRollupStore() {
        return new MemoryForecastRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastRollupStore newCachedForecastRollupStore(ForecastRollupStore inner, int ttl, Clock clock) {
        return new CachedForecastRollupStore(inner, Caches.<ForecastRollup>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ForecastRollup> findForecastRollups(ForecastRollupStore store, ForecastRollupQuery query) {
        return query.apply(store.list());
    }
}
