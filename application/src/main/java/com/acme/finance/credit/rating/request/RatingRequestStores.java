package com.acme.finance.credit.rating.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RatingRequestStores {
    private RatingRequestStores() {}

    public static RatingRequestStore newMemoryRatingRequestStore() {
        return new MemoryRatingRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static RatingRequestStore newCachedRatingRequestStore(RatingRequestStore inner, int ttl, Clock clock) {
        return new CachedRatingRequestStore(inner, Caches.<RatingRequest>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<RatingRequest> findRatingRequests(RatingRequestStore store, RatingRequestQuery query) {
        return query.apply(store.list());
    }
}
