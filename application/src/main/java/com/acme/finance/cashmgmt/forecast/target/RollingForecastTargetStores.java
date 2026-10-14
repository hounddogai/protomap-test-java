package com.acme.finance.cashmgmt.forecast.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingForecastTargetStores {
    private RollingForecastTargetStores() {}

    public static RollingForecastTargetStore newMemoryRollingForecastTargetStore() {
        return new MemoryRollingForecastTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingForecastTargetStore newCachedRollingForecastTargetStore(RollingForecastTargetStore inner, int ttl, Clock clock) {
        return new CachedRollingForecastTargetStore(
                inner,
                Caches.<RollingForecastTarget>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RollingForecastTarget> findRollingForecastTargets(RollingForecastTargetStore store, RollingForecastTargetQuery query) {
        return query.apply(store.list());
    }
}
