package com.acme.finance.leasing.lease.leaseplan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledLeaseScheduleStores {
    private ScheduledLeaseScheduleStores() {}

    public static ScheduledLeaseScheduleStore newMemoryScheduledLeaseScheduleStore() {
        return new MemoryScheduledLeaseScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledLeaseScheduleStore newCachedScheduledLeaseScheduleStore(ScheduledLeaseScheduleStore inner, int ttl, Clock clock) {
        return new CachedScheduledLeaseScheduleStore(
                inner,
                Caches.<ScheduledLeaseSchedule>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledLeaseSchedule> findScheduledLeaseSchedules(ScheduledLeaseScheduleStore store, ScheduledLeaseScheduleQuery query) {
        return query.apply(store.list());
    }
}
