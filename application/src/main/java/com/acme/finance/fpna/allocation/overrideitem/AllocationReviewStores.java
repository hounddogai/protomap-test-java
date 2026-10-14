package com.acme.finance.fpna.allocation.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationReviewStores {
    private AllocationReviewStores() {}

    public static AllocationReviewStore newMemoryAllocationReviewStore() {
        return new MemoryAllocationReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationReviewStore newCachedAllocationReviewStore(AllocationReviewStore inner, int ttl, Clock clock) {
        return new CachedAllocationReviewStore(inner, Caches.<AllocationReview>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<AllocationReview> findAllocationReviews(AllocationReviewStore store, AllocationReviewQuery query) {
        return query.apply(store.list());
    }
}
