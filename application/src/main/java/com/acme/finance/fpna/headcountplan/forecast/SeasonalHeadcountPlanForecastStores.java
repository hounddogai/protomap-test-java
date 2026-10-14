package com.acme.finance.fpna.headcountplan.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalHeadcountPlanForecastStores {
    private SeasonalHeadcountPlanForecastStores() {}

    public static SeasonalHeadcountPlanForecastStore newMemorySeasonalHeadcountPlanForecastStore() {
        return new MemorySeasonalHeadcountPlanForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalHeadcountPlanForecastStore newCachedSeasonalHeadcountPlanForecastStore(SeasonalHeadcountPlanForecastStore inner, int ttl, Clock clock) {
        return new CachedSeasonalHeadcountPlanForecastStore(
                inner,
                Caches.<SeasonalHeadcountPlanForecast>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalHeadcountPlanForecast> findSeasonalHeadcountPlanForecasts(SeasonalHeadcountPlanForecastStore store, SeasonalHeadcountPlanForecastQuery query) {
        return query.apply(store.list());
    }
}
