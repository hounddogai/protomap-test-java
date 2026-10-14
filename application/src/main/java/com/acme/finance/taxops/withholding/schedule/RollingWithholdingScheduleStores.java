package com.acme.finance.taxops.withholding.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingWithholdingScheduleStores {
    private RollingWithholdingScheduleStores() {}

    public static RollingWithholdingScheduleStore newMemoryRollingWithholdingScheduleStore() {
        return new MemoryRollingWithholdingScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingWithholdingScheduleStore newCachedRollingWithholdingScheduleStore(RollingWithholdingScheduleStore inner, int ttl, Clock clock) {
        return new CachedRollingWithholdingScheduleStore(
                inner,
                Caches.<RollingWithholdingSchedule>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<RollingWithholdingSchedule> findRollingWithholdingSchedules(RollingWithholdingScheduleStore store, RollingWithholdingScheduleQuery query) {
        return query.apply(store.list());
    }
}
