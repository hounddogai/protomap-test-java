package com.acme.finance.regreport.template.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryTemplateReviewStores {
    private PrimaryTemplateReviewStores() {}

    public static PrimaryTemplateReviewStore newMemoryPrimaryTemplateReviewStore() {
        return new MemoryPrimaryTemplateReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryTemplateReviewStore newCachedPrimaryTemplateReviewStore(PrimaryTemplateReviewStore inner, int ttl, Clock clock) {
        return new CachedPrimaryTemplateReviewStore(
                inner,
                Caches.<PrimaryTemplateReview>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryTemplateReview> findPrimaryTemplateReviews(PrimaryTemplateReviewStore store, PrimaryTemplateReviewQuery query) {
        return query.apply(store.list());
    }
}
