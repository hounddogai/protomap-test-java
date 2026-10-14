package com.acme.finance.credit.rating.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RatingForecastStores {
    private RatingForecastStores() {}

    public static RatingForecastStore newMemoryRatingForecastStore() {
        return new MemoryRatingForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static RatingForecastStore newCachedRatingForecastStore(RatingForecastStore inner, int ttl, Clock clock) {
        return new CachedRatingForecastStore(inner, Caches.<RatingForecast>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<RatingForecast> findRatingForecasts(RatingForecastStore store, RatingForecastQuery query) {
        return query.apply(store.list());
    }
}
