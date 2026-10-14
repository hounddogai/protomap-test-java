package com.acme.finance.leasing.lease.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LeaseScheduleStores {
    private LeaseScheduleStores() {}

    public static LeaseScheduleStore newMemoryLeaseScheduleStore() {
        return new MemoryLeaseScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static LeaseScheduleStore newCachedLeaseScheduleStore(LeaseScheduleStore inner, int ttl, Clock clock) {
        return new CachedLeaseScheduleStore(inner, Caches.<LeaseSchedule>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<LeaseSchedule> findLeaseSchedules(LeaseScheduleStore store, LeaseScheduleQuery query) {
        return query.apply(store.list());
    }
}
