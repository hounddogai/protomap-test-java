package com.acme.finance.taxops.taxlot.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingTaxLotReviewStores {
    private PendingTaxLotReviewStores() {}

    public static PendingTaxLotReviewStore newMemoryPendingTaxLotReviewStore() {
        return new MemoryPendingTaxLotReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingTaxLotReviewStore newCachedPendingTaxLotReviewStore(PendingTaxLotReviewStore inner, int ttl, Clock clock) {
        return new CachedPendingTaxLotReviewStore(
                inner,
                Caches.<PendingTaxLotReview>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PendingTaxLotReview> findPendingTaxLotReviews(PendingTaxLotReviewStore store, PendingTaxLotReviewQuery query) {
        return query.apply(store.list());
    }
}
