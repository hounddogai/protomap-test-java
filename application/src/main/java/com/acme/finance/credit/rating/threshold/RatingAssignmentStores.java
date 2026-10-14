package com.acme.finance.credit.rating.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RatingAssignmentStores {
    private RatingAssignmentStores() {}

    public static RatingAssignmentStore newMemoryRatingAssignmentStore() {
        return new MemoryRatingAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static RatingAssignmentStore newCachedRatingAssignmentStore(RatingAssignmentStore inner, int ttl, Clock clock) {
        return new CachedRatingAssignmentStore(inner, Caches.<RatingAssignment>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<RatingAssignment> findRatingAssignments(RatingAssignmentStore store, RatingAssignmentQuery query) {
        return query.apply(store.list());
    }
}
