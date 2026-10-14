package com.acme.finance.regreport.filing.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveFilingScheduleStores {
    private AdaptiveFilingScheduleStores() {}

    public static AdaptiveFilingScheduleStore newMemoryAdaptiveFilingScheduleStore() {
        return new MemoryAdaptiveFilingScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveFilingScheduleStore newCachedAdaptiveFilingScheduleStore(AdaptiveFilingScheduleStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveFilingScheduleStore(
                inner,
                Caches.<AdaptiveFilingSchedule>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveFilingSchedule> findAdaptiveFilingSchedules(AdaptiveFilingScheduleStore store, AdaptiveFilingScheduleQuery query) {
        return query.apply(store.list());
    }
}
