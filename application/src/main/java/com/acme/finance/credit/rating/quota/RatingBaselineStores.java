package com.acme.finance.credit.rating.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RatingBaselineStores {
    private RatingBaselineStores() {}

    public static RatingBaselineStore newMemoryRatingBaselineStore() {
        return new MemoryRatingBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static RatingBaselineStore newCachedRatingBaselineStore(RatingBaselineStore inner, int ttl, Clock clock) {
        return new CachedRatingBaselineStore(inner, Caches.<RatingBaseline>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<RatingBaseline> findRatingBaselines(RatingBaselineStore store, RatingBaselineQuery query) {
        return query.apply(store.list());
    }
}
