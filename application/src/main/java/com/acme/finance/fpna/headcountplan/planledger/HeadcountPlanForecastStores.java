package com.acme.finance.fpna.headcountplan.planledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class HeadcountPlanForecastStores {
    private HeadcountPlanForecastStores() {}

    public static HeadcountPlanForecastStore newMemoryHeadcountPlanForecastStore() {
        return new MemoryHeadcountPlanForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static HeadcountPlanForecastStore newCachedHeadcountPlanForecastStore(HeadcountPlanForecastStore inner, int ttl, Clock clock) {
        return new CachedHeadcountPlanForecastStore(
                inner,
                Caches.<HeadcountPlanForecast>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<HeadcountPlanForecast> findHeadcountPlanForecasts(HeadcountPlanForecastStore store, HeadcountPlanForecastQuery query) {
        return query.apply(store.list());
    }
}
