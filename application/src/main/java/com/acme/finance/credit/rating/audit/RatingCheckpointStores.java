package com.acme.finance.credit.rating.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RatingCheckpointStores {
    private RatingCheckpointStores() {}

    public static RatingCheckpointStore newMemoryRatingCheckpointStore() {
        return new MemoryRatingCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static RatingCheckpointStore newCachedRatingCheckpointStore(RatingCheckpointStore inner, int ttl, Clock clock) {
        return new CachedRatingCheckpointStore(inner, Caches.<RatingCheckpoint>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<RatingCheckpoint> findRatingCheckpoints(RatingCheckpointStore store, RatingCheckpointQuery query) {
        return query.apply(store.list());
    }
}
