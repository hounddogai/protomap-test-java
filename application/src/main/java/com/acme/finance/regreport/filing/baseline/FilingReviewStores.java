package com.acme.finance.regreport.filing.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingReviewStores {
    private FilingReviewStores() {}

    public static FilingReviewStore newMemoryFilingReviewStore() {
        return new MemoryFilingReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingReviewStore newCachedFilingReviewStore(FilingReviewStore inner, int ttl, Clock clock) {
        return new CachedFilingReviewStore(inner, Caches.<FilingReview>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<FilingReview> findFilingReviews(FilingReviewStore store, FilingReviewQuery query) {
        return query.apply(store.list());
    }
}
