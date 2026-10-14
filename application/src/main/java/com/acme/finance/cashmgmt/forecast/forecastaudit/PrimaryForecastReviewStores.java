package com.acme.finance.cashmgmt.forecast.forecastaudit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryForecastReviewStores {
    private PrimaryForecastReviewStores() {}

    public static PrimaryForecastReviewStore newMemoryPrimaryForecastReviewStore() {
        return new MemoryPrimaryForecastReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryForecastReviewStore newCachedPrimaryForecastReviewStore(PrimaryForecastReviewStore inner, int ttl, Clock clock) {
        return new CachedPrimaryForecastReviewStore(
                inner,
                Caches.<PrimaryForecastReview>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryForecastReview> findPrimaryForecastReviews(PrimaryForecastReviewStore store, PrimaryForecastReviewQuery query) {
        return query.apply(store.list());
    }
}
