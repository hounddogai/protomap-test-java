package com.acme.finance.credit.rating.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RatingCycleStores {
    private RatingCycleStores() {}

    public static RatingCycleStore newMemoryRatingCycleStore() {
        return new MemoryRatingCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static RatingCycleStore newCachedRatingCycleStore(RatingCycleStore inner, int ttl, Clock clock) {
        return new CachedRatingCycleStore(inner, Caches.<RatingCycle>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<RatingCycle> findRatingCycles(RatingCycleStore store, RatingCycleQuery query) {
        return query.apply(store.list());
    }
}
