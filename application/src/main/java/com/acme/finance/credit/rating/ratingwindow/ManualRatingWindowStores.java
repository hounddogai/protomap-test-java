package com.acme.finance.credit.rating.ratingwindow;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualRatingWindowStores {
    private ManualRatingWindowStores() {}

    public static ManualRatingWindowStore newMemoryManualRatingWindowStore() {
        return new MemoryManualRatingWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualRatingWindowStore newCachedManualRatingWindowStore(ManualRatingWindowStore inner, int ttl, Clock clock) {
        return new CachedManualRatingWindowStore(inner, Caches.<ManualRatingWindow>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ManualRatingWindow> findManualRatingWindows(ManualRatingWindowStore store, ManualRatingWindowQuery query) {
        return query.apply(store.list());
    }
}
