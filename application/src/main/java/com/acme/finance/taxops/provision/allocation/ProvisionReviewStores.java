package com.acme.finance.taxops.provision.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ProvisionReviewStores {
    private ProvisionReviewStores() {}

    public static ProvisionReviewStore newMemoryProvisionReviewStore() {
        return new MemoryProvisionReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static ProvisionReviewStore newCachedProvisionReviewStore(ProvisionReviewStore inner, int ttl, Clock clock) {
        return new CachedProvisionReviewStore(inner, Caches.<ProvisionReview>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ProvisionReview> findProvisionReviews(ProvisionReviewStore store, ProvisionReviewQuery query) {
        return query.apply(store.list());
    }
}
