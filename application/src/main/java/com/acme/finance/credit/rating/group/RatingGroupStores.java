package com.acme.finance.credit.rating.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RatingGroupStores {
    private RatingGroupStores() {}

    public static RatingGroupStore newMemoryRatingGroupStore() {
        return new MemoryRatingGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static RatingGroupStore newCachedRatingGroupStore(RatingGroupStore inner, int ttl, Clock clock) {
        return new CachedRatingGroupStore(inner, Caches.<RatingGroup>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<RatingGroup> findRatingGroups(RatingGroupStore store, RatingGroupQuery query) {
        return query.apply(store.list());
    }
}
