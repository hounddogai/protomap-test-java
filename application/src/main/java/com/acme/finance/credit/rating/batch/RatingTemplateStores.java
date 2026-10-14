package com.acme.finance.credit.rating.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RatingTemplateStores {
    private RatingTemplateStores() {}

    public static RatingTemplateStore newMemoryRatingTemplateStore() {
        return new MemoryRatingTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static RatingTemplateStore newCachedRatingTemplateStore(RatingTemplateStore inner, int ttl, Clock clock) {
        return new CachedRatingTemplateStore(inner, Caches.<RatingTemplate>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<RatingTemplate> findRatingTemplates(RatingTemplateStore store, RatingTemplateQuery query) {
        return query.apply(store.list());
    }
}
