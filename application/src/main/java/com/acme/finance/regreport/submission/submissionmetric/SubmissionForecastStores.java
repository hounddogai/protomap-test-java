package com.acme.finance.regreport.submission.submissionmetric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SubmissionForecastStores {
    private SubmissionForecastStores() {}

    public static SubmissionForecastStore newMemorySubmissionForecastStore() {
        return new MemorySubmissionForecastStore(new HashMap<>(), new ArrayList<>());
    }

    public static SubmissionForecastStore newCachedSubmissionForecastStore(SubmissionForecastStore inner, int ttl, Clock clock) {
        return new CachedSubmissionForecastStore(inner, Caches.<SubmissionForecast>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<SubmissionForecast> findSubmissionForecasts(SubmissionForecastStore store, SubmissionForecastQuery query) {
        return query.apply(store.list());
    }
}
