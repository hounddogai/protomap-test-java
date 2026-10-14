package com.acme.finance.credit.rating.ratingwindow;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RatingScheduleStores {
    private RatingScheduleStores() {}

    public static RatingScheduleStore newMemoryRatingScheduleStore() {
        return new MemoryRatingScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static RatingScheduleStore newCachedRatingScheduleStore(RatingScheduleStore inner, int ttl, Clock clock) {
        return new CachedRatingScheduleStore(inner, Caches.<RatingSchedule>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<RatingSchedule> findRatingSchedules(RatingScheduleStore store, RatingScheduleQuery query) {
        return query.apply(store.list());
    }
}
