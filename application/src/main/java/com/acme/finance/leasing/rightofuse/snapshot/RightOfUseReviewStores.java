package com.acme.finance.leasing.rightofuse.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RightOfUseReviewStores {
    private RightOfUseReviewStores() {}

    public static RightOfUseReviewStore newMemoryRightOfUseReviewStore() {
        return new MemoryRightOfUseReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static RightOfUseReviewStore newCachedRightOfUseReviewStore(RightOfUseReviewStore inner, int ttl, Clock clock) {
        return new CachedRightOfUseReviewStore(inner, Caches.<RightOfUseReview>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<RightOfUseReview> findRightOfUseReviews(RightOfUseReviewStore store, RightOfUseReviewQuery query) {
        return query.apply(store.list());
    }
}
