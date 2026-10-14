package com.acme.finance.cashmgmt.forecast.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultForecastReviewStores {
    private DefaultForecastReviewStores() {}

    public static DefaultForecastReviewStore newMemoryDefaultForecastReviewStore() {
        return new MemoryDefaultForecastReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultForecastReviewStore newCachedDefaultForecastReviewStore(DefaultForecastReviewStore inner, int ttl, Clock clock) {
        return new CachedDefaultForecastReviewStore(
                inner,
                Caches.<DefaultForecastReview>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<DefaultForecastReview> findDefaultForecastReviews(DefaultForecastReviewStore store, DefaultForecastReviewQuery query) {
        return query.apply(store.list());
    }
}
