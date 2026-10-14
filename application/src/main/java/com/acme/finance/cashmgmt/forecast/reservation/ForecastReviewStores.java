package com.acme.finance.cashmgmt.forecast.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastReviewStores {
    private ForecastReviewStores() {}

    public static ForecastReviewStore newMemoryForecastReviewStore() {
        return new MemoryForecastReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastReviewStore newCachedForecastReviewStore(ForecastReviewStore inner, int ttl, Clock clock) {
        return new CachedForecastReviewStore(inner, Caches.<ForecastReview>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ForecastReview> findForecastReviews(ForecastReviewStore store, ForecastReviewQuery query) {
        return query.apply(store.list());
    }
}
