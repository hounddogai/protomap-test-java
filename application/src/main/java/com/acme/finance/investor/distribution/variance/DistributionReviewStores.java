package com.acme.finance.investor.distribution.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DistributionReviewStores {
    private DistributionReviewStores() {}

    public static DistributionReviewStore newMemoryDistributionReviewStore() {
        return new MemoryDistributionReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static DistributionReviewStore newCachedDistributionReviewStore(DistributionReviewStore inner, int ttl, Clock clock) {
        return new CachedDistributionReviewStore(inner, Caches.<DistributionReview>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<DistributionReview> findDistributionReviews(DistributionReviewStore store, DistributionReviewQuery query) {
        return query.apply(store.list());
    }
}
