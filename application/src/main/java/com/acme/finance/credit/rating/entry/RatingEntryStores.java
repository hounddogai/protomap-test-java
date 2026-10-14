package com.acme.finance.credit.rating.entry;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RatingEntryStores {
    private RatingEntryStores() {}

    public static RatingEntryStore newMemoryRatingEntryStore() {
        return new MemoryRatingEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static RatingEntryStore newCachedRatingEntryStore(RatingEntryStore inner, int ttl, Clock clock) {
        return new CachedRatingEntryStore(inner, Caches.<RatingEntry>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<RatingEntry> findRatingEntries(RatingEntryStore store, RatingEntryQuery query) {
        return query.apply(store.list());
    }
}
