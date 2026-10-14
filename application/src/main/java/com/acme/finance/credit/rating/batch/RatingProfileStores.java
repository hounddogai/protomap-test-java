package com.acme.finance.credit.rating.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RatingProfileStores {
    private RatingProfileStores() {}

    public static RatingProfileStore newMemoryRatingProfileStore() {
        return new MemoryRatingProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static RatingProfileStore newCachedRatingProfileStore(RatingProfileStore inner, int ttl, Clock clock) {
        return new CachedRatingProfileStore(inner, Caches.<RatingProfile>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<RatingProfile> findRatingProfiles(RatingProfileStore store, RatingProfileQuery query) {
        return query.apply(store.list());
    }
}
