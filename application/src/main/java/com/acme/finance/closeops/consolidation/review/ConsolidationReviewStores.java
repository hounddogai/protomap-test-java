package com.acme.finance.closeops.consolidation.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ConsolidationReviewStores {
    private ConsolidationReviewStores() {}

    public static ConsolidationReviewStore newMemoryConsolidationReviewStore() {
        return new MemoryConsolidationReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static ConsolidationReviewStore newCachedConsolidationReviewStore(ConsolidationReviewStore inner, int ttl, Clock clock) {
        return new CachedConsolidationReviewStore(
                inner,
                Caches.<ConsolidationReview>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ConsolidationReview> findConsolidationReviews(ConsolidationReviewStore store, ConsolidationReviewQuery query) {
        return query.apply(store.list());
    }
}
