package com.acme.finance.regreport.validation.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveValidationScheduleStores {
    private AdaptiveValidationScheduleStores() {}

    public static AdaptiveValidationScheduleStore newMemoryAdaptiveValidationScheduleStore() {
        return new MemoryAdaptiveValidationScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveValidationScheduleStore newCachedAdaptiveValidationScheduleStore(AdaptiveValidationScheduleStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveValidationScheduleStore(
                inner,
                Caches.<AdaptiveValidationSchedule>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveValidationSchedule> findAdaptiveValidationSchedules(AdaptiveValidationScheduleStore store, AdaptiveValidationScheduleQuery query) {
        return query.apply(store.list());
    }
}
