package com.acme.finance.credit.rating.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientRatingForecastStores {
    private LenientRatingForecastStores() {}

    public static LenientRatingForecastStore newMemoryLenientRatingForecastStore() {
        return new MemoryLenientRatingForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientRatingForecastStore newCachedLenientRatingForecastStore(LenientRatingForecastStore inner, int ttl, Clock clock) {
        return new CachedLenientRatingForecastStore(
                inner,
                Caches.<LenientRatingForecast>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<LenientRatingForecast> findLenientRatingForecasts(LenientRatingForecastStore store, LenientRatingForecastQuery query) {
        return query.apply(store.list());
    }
}
