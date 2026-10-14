package com.acme.finance.leasing.rightofuse.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RightOfUseScheduleStores {
    private RightOfUseScheduleStores() {}

    public static RightOfUseScheduleStore newMemoryRightOfUseScheduleStore() {
        return new MemoryRightOfUseScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static RightOfUseScheduleStore newCachedRightOfUseScheduleStore(RightOfUseScheduleStore inner, int ttl, Clock clock) {
        return new CachedRightOfUseScheduleStore(inner, Caches.<RightOfUseSchedule>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<RightOfUseSchedule> findRightOfUseSchedules(RightOfUseScheduleStore store, RightOfUseScheduleQuery query) {
        return query.apply(store.list());
    }
}
