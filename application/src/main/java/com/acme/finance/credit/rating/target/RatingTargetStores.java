package com.acme.finance.credit.rating.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RatingTargetStores {
    private RatingTargetStores() {}

    public static RatingTargetStore newMemoryRatingTargetStore() {
        return new MemoryRatingTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static RatingTargetStore newCachedRatingTargetStore(RatingTargetStore inner, int ttl, Clock clock) {
        return new CachedRatingTargetStore(inner, Caches.<RatingTarget>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<RatingTarget> findRatingTargets(RatingTargetStore store, RatingTargetQuery query) {
        return query.apply(store.list());
    }
}
