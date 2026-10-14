package com.acme.finance.regreport.template.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TemplateReviewStores {
    private TemplateReviewStores() {}

    public static TemplateReviewStore newMemoryTemplateReviewStore() {
        return new MemoryTemplateReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static TemplateReviewStore newCachedTemplateReviewStore(TemplateReviewStore inner, int ttl, Clock clock) {
        return new CachedTemplateReviewStore(inner, Caches.<TemplateReview>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<TemplateReview> findTemplateReviews(TemplateReviewStore store, TemplateReviewQuery query) {
        return query.apply(store.list());
    }
}
