package com.acme.finance.leasing.rightofuse.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveRightOfUseScheduleStores {
    private AdaptiveRightOfUseScheduleStores() {}

    public static AdaptiveRightOfUseScheduleStore newMemoryAdaptiveRightOfUseScheduleStore() {
        return new MemoryAdaptiveRightOfUseScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveRightOfUseScheduleStore newCachedAdaptiveRightOfUseScheduleStore(AdaptiveRightOfUseScheduleStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveRightOfUseScheduleStore(
                inner,
                Caches.<AdaptiveRightOfUseSchedule>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveRightOfUseSchedule> findAdaptiveRightOfUseSchedules(AdaptiveRightOfUseScheduleStore store, AdaptiveRightOfUseScheduleQuery query) {
        return query.apply(store.list());
    }
}
