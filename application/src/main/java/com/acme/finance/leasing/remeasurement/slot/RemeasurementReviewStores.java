package com.acme.finance.leasing.remeasurement.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RemeasurementReviewStores {
    private RemeasurementReviewStores() {}

    public static RemeasurementReviewStore newMemoryRemeasurementReviewStore() {
        return new MemoryRemeasurementReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static RemeasurementReviewStore newCachedRemeasurementReviewStore(RemeasurementReviewStore inner, int ttl, Clock clock) {
        return new CachedRemeasurementReviewStore(inner, Caches.<RemeasurementReview>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<RemeasurementReview> findRemeasurementReviews(RemeasurementReviewStore store, RemeasurementReviewQuery query) {
        return query.apply(store.list());
    }
}
