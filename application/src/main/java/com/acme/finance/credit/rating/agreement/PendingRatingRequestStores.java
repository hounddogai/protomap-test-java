package com.acme.finance.credit.rating.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingRatingRequestStores {
    private PendingRatingRequestStores() {}

    public static PendingRatingRequestStore newMemoryPendingRatingRequestStore() {
        return new MemoryPendingRatingRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingRatingRequestStore newCachedPendingRatingRequestStore(PendingRatingRequestStore inner, int ttl, Clock clock) {
        return new CachedPendingRatingRequestStore(
                inner,
                Caches.<PendingRatingRequest>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PendingRatingRequest> findPendingRatingRequests(PendingRatingRequestStore store, PendingRatingRequestQuery query) {
        return query.apply(store.list());
    }
}
