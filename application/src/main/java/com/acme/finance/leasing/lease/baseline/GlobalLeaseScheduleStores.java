package com.acme.finance.leasing.lease.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalLeaseScheduleStores {
    private GlobalLeaseScheduleStores() {}

    public static GlobalLeaseScheduleStore newMemoryGlobalLeaseScheduleStore() {
        return new MemoryGlobalLeaseScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalLeaseScheduleStore newCachedGlobalLeaseScheduleStore(GlobalLeaseScheduleStore inner, int ttl, Clock clock) {
        return new CachedGlobalLeaseScheduleStore(
                inner,
                Caches.<GlobalLeaseSchedule>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<GlobalLeaseSchedule> findGlobalLeaseSchedules(GlobalLeaseScheduleStore store, GlobalLeaseScheduleQuery query) {
        return query.apply(store.list());
    }
}
