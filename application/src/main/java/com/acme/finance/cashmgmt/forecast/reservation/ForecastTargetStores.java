package com.acme.finance.cashmgmt.forecast.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastTargetStores {
    private ForecastTargetStores() {}

    public static ForecastTargetStore newMemoryForecastTargetStore() {
        return new MemoryForecastTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastTargetStore newCachedForecastTargetStore(ForecastTargetStore inner, int ttl, Clock clock) {
        return new CachedForecastTargetStore(inner, Caches.<ForecastTarget>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<ForecastTarget> findForecastTargets(ForecastTargetStore store, ForecastTargetQuery query) {
        return query.apply(store.list());
    }
}
