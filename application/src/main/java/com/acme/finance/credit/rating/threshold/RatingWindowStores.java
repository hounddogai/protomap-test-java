package com.acme.finance.credit.rating.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RatingWindowStores {
    private RatingWindowStores() {}

    public static RatingWindowStore newMemoryRatingWindowStore() {
        return new MemoryRatingWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static RatingWindowStore newCachedRatingWindowStore(RatingWindowStore inner, int ttl, Clock clock) {
        return new CachedRatingWindowStore(inner, Caches.<RatingWindow>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<RatingWindow> findRatingWindows(RatingWindowStore store, RatingWindowQuery query) {
        return query.apply(store.list());
    }
}
