package com.acme.finance.credit.rating.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RatingThresholdStores {
    private RatingThresholdStores() {}

    public static RatingThresholdStore newMemoryRatingThresholdStore() {
        return new MemoryRatingThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static RatingThresholdStore newCachedRatingThresholdStore(RatingThresholdStore inner, int ttl, Clock clock) {
        return new CachedRatingThresholdStore(inner, Caches.<RatingThreshold>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<RatingThreshold> findRatingThresholds(RatingThresholdStore store, RatingThresholdQuery query) {
        return query.apply(store.list());
    }
}
