package com.acme.finance.credit.rating.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RatingBundleStores {
    private RatingBundleStores() {}

    public static RatingBundleStore newMemoryRatingBundleStore() {
        return new MemoryRatingBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static RatingBundleStore newCachedRatingBundleStore(RatingBundleStore inner, int ttl, Clock clock) {
        return new CachedRatingBundleStore(inner, Caches.<RatingBundle>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<RatingBundle> findRatingBundles(RatingBundleStore store, RatingBundleQuery query) {
        return query.apply(store.list());
    }
}
