package com.acme.finance.credit.rating.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveRatingAssignmentStores {
    private AdaptiveRatingAssignmentStores() {}

    public static AdaptiveRatingAssignmentStore newMemoryAdaptiveRatingAssignmentStore() {
        return new MemoryAdaptiveRatingAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveRatingAssignmentStore newCachedAdaptiveRatingAssignmentStore(AdaptiveRatingAssignmentStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveRatingAssignmentStore(
                inner,
                Caches.<AdaptiveRatingAssignment>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveRatingAssignment> findAdaptiveRatingAssignments(AdaptiveRatingAssignmentStore store, AdaptiveRatingAssignmentQuery query) {
        return query.apply(store.list());
    }
}
