package com.acme.finance.credit.rating.exception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RatingExceptionStores {
    private RatingExceptionStores() {}

    public static RatingExceptionStore newMemoryRatingExceptionStore() {
        return new MemoryRatingExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static RatingExceptionStore newCachedRatingExceptionStore(RatingExceptionStore inner, int ttl, Clock clock) {
        return new CachedRatingExceptionStore(inner, Caches.<RatingException>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<RatingException> findRatingExceptions(RatingExceptionStore store, RatingExceptionQuery query) {
        return query.apply(store.list());
    }
}
