package com.acme.finance.credit.rating.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RatingDraftStores {
    private RatingDraftStores() {}

    public static RatingDraftStore newMemoryRatingDraftStore() {
        return new MemoryRatingDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static RatingDraftStore newCachedRatingDraftStore(RatingDraftStore inner, int ttl, Clock clock) {
        return new CachedRatingDraftStore(inner, Caches.<RatingDraft>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<RatingDraft> findRatingDrafts(RatingDraftStore store, RatingDraftQuery query) {
        return query.apply(store.list());
    }
}
