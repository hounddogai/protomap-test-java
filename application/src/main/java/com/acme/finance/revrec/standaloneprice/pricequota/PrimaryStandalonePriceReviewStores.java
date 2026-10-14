package com.acme.finance.revrec.standaloneprice.pricequota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryStandalonePriceReviewStores {
    private PrimaryStandalonePriceReviewStores() {}

    public static PrimaryStandalonePriceReviewStore newMemoryPrimaryStandalonePriceReviewStore() {
        return new MemoryPrimaryStandalonePriceReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryStandalonePriceReviewStore newCachedPrimaryStandalonePriceReviewStore(PrimaryStandalonePriceReviewStore inner, int ttl, Clock clock) {
        return new CachedPrimaryStandalonePriceReviewStore(
                inner,
                Caches.<PrimaryStandalonePriceReview>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryStandalonePriceReview> findPrimaryStandalonePriceReviews(PrimaryStandalonePriceReviewStore store, PrimaryStandalonePriceReviewQuery query) {
        return query.apply(store.list());
    }
}
