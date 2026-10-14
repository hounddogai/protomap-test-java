package com.acme.finance.credit.rating.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualRatingEntryStores {
    private ManualRatingEntryStores() {}

    public static ManualRatingEntryStore newMemoryManualRatingEntryStore() {
        return new MemoryManualRatingEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualRatingEntryStore newCachedManualRatingEntryStore(ManualRatingEntryStore inner, int ttl, Clock clock) {
        return new CachedManualRatingEntryStore(inner, Caches.<ManualRatingEntry>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ManualRatingEntry> findManualRatingEntries(ManualRatingEntryStore store, ManualRatingEntryQuery query) {
        return query.apply(store.list());
    }
}
