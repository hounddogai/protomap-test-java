package com.acme.finance.revrec.standaloneprice.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StandalonePriceReviewStores {
    private StandalonePriceReviewStores() {}

    public static StandalonePriceReviewStore newMemoryStandalonePriceReviewStore() {
        return new MemoryStandalonePriceReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static StandalonePriceReviewStore newCachedStandalonePriceReviewStore(StandalonePriceReviewStore inner, int ttl, Clock clock) {
        return new CachedStandalonePriceReviewStore(
                inner,
                Caches.<StandalonePriceReview>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<StandalonePriceReview> findStandalonePriceReviews(StandalonePriceReviewStore store, StandalonePriceReviewQuery query) {
        return query.apply(store.list());
    }
}
