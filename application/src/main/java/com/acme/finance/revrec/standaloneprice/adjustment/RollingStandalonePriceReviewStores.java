package com.acme.finance.revrec.standaloneprice.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingStandalonePriceReviewStores {
    private RollingStandalonePriceReviewStores() {}

    public static RollingStandalonePriceReviewStore newMemoryRollingStandalonePriceReviewStore() {
        return new MemoryRollingStandalonePriceReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingStandalonePriceReviewStore newCachedRollingStandalonePriceReviewStore(RollingStandalonePriceReviewStore inner, int ttl, Clock clock) {
        return new CachedRollingStandalonePriceReviewStore(
                inner,
                Caches.<RollingStandalonePriceReview>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RollingStandalonePriceReview> findRollingStandalonePriceReviews(RollingStandalonePriceReviewStore store, RollingStandalonePriceReviewQuery query) {
        return query.apply(store.list());
    }
}
