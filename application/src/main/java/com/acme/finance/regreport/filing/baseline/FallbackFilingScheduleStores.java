package com.acme.finance.regreport.filing.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackFilingScheduleStores {
    private FallbackFilingScheduleStores() {}

    public static FallbackFilingScheduleStore newMemoryFallbackFilingScheduleStore() {
        return new MemoryFallbackFilingScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackFilingScheduleStore newCachedFallbackFilingScheduleStore(FallbackFilingScheduleStore inner, int ttl, Clock clock) {
        return new CachedFallbackFilingScheduleStore(
                inner,
                Caches.<FallbackFilingSchedule>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<FallbackFilingSchedule> findFallbackFilingSchedules(FallbackFilingScheduleStore store, FallbackFilingScheduleQuery query) {
        return query.apply(store.list());
    }
}
