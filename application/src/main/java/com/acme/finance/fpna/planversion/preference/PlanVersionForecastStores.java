package com.acme.finance.fpna.planversion.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PlanVersionForecastStores {
    private PlanVersionForecastStores() {}

    public static PlanVersionForecastStore newMemoryPlanVersionForecastStore() {
        return new MemoryPlanVersionForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static PlanVersionForecastStore newCachedPlanVersionForecastStore(PlanVersionForecastStore inner, int ttl, Clock clock) {
        return new CachedPlanVersionForecastStore(inner, Caches.<PlanVersionForecast>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<PlanVersionForecast> findPlanVersionForecasts(PlanVersionForecastStore store, PlanVersionForecastQuery query) {
        return query.apply(store.list());
    }
}
