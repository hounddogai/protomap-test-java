package com.acme.finance.credit.rating.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryRatingWindowStores {
    private PrimaryRatingWindowStores() {}

    public static PrimaryRatingWindowStore newMemoryPrimaryRatingWindowStore() {
        return new MemoryPrimaryRatingWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryRatingWindowStore newCachedPrimaryRatingWindowStore(PrimaryRatingWindowStore inner, int ttl, Clock clock) {
        return new CachedPrimaryRatingWindowStore(
                inner,
                Caches.<PrimaryRatingWindow>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryRatingWindow> findPrimaryRatingWindows(PrimaryRatingWindowStore store, PrimaryRatingWindowQuery query) {
        return query.apply(store.list());
    }
}
