package com.acme.finance.regreport.submission.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SubmissionReviewStores {
    private SubmissionReviewStores() {}

    public static SubmissionReviewStore newMemorySubmissionReviewStore() {
        return new MemorySubmissionReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static SubmissionReviewStore newCachedSubmissionReviewStore(SubmissionReviewStore inner, int ttl, Clock clock) {
        return new CachedSubmissionReviewStore(inner, Caches.<SubmissionReview>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<SubmissionReview> findSubmissionReviews(SubmissionReviewStore store, SubmissionReviewQuery query) {
        return query.apply(store.list());
    }
}
