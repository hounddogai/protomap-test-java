package com.acme.finance.taxops.nexus.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NexusReviewStores {
    private NexusReviewStores() {}

    public static NexusReviewStore newMemoryNexusReviewStore() {
        return new MemoryNexusReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static NexusReviewStore newCachedNexusReviewStore(NexusReviewStore inner, int ttl, Clock clock) {
        return new CachedNexusReviewStore(inner, Caches.<NexusReview>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<NexusReview> findNexusReviews(NexusReviewStore store, NexusReviewQuery query) {
        return query.apply(store.list());
    }
}
