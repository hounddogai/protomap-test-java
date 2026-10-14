package com.acme.finance.credit.rating.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RatingPreferenceStores {
    private RatingPreferenceStores() {}

    public static RatingPreferenceStore newMemoryRatingPreferenceStore() {
        return new MemoryRatingPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static RatingPreferenceStore newCachedRatingPreferenceStore(RatingPreferenceStore inner, int ttl, Clock clock) {
        return new CachedRatingPreferenceStore(inner, Caches.<RatingPreference>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<RatingPreference> findRatingPreferences(RatingPreferenceStore store, RatingPreferenceQuery query) {
        return query.apply(store.list());
    }
}
