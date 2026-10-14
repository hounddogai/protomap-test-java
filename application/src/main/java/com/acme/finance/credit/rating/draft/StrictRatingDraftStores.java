package com.acme.finance.credit.rating.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictRatingDraftStores {
    private StrictRatingDraftStores() {}

    public static StrictRatingDraftStore newMemoryStrictRatingDraftStore() {
        return new MemoryStrictRatingDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictRatingDraftStore newCachedStrictRatingDraftStore(StrictRatingDraftStore inner, int ttl, Clock clock) {
        return new CachedStrictRatingDraftStore(inner, Caches.<StrictRatingDraft>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<StrictRatingDraft> findStrictRatingDrafts(StrictRatingDraftStore store, StrictRatingDraftQuery query) {
        return query.apply(store.list());
    }
}
