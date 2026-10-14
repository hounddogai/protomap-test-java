package com.acme.finance.credit.rating.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalRatingForecastStores {
    private GlobalRatingForecastStores() {}

    public static GlobalRatingForecastStore newMemoryGlobalRatingForecastStore() {
        return new MemoryGlobalRatingForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalRatingForecastStore newCachedGlobalRatingForecastStore(GlobalRatingForecastStore inner, int ttl, Clock clock) {
        return new CachedGlobalRatingForecastStore(
                inner,
                Caches.<GlobalRatingForecast>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<GlobalRatingForecast> findGlobalRatingForecasts(GlobalRatingForecastStore store, GlobalRatingForecastQuery query) {
        return query.apply(store.list());
    }
}
