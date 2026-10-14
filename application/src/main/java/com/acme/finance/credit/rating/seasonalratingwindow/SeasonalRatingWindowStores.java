package com.acme.finance.credit.rating.seasonalratingwindow;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalRatingWindowStores {
    private SeasonalRatingWindowStores() {}

    public static SeasonalRatingWindowStore newMemorySeasonalRatingWindowStore() {
        return new MemorySeasonalRatingWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalRatingWindowStore newCachedSeasonalRatingWindowStore(SeasonalRatingWindowStore inner, int ttl, Clock clock) {
        return new CachedSeasonalRatingWindowStore(
                inner,
                Caches.<SeasonalRatingWindow>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalRatingWindow> findSeasonalRatingWindows(SeasonalRatingWindowStore store, SeasonalRatingWindowQuery query) {
        return query.apply(store.list());
    }
}
