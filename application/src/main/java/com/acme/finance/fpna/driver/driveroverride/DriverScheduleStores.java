package com.acme.finance.fpna.driver.driveroverride;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DriverScheduleStores {
    private DriverScheduleStores() {}

    public static DriverScheduleStore newMemoryDriverScheduleStore() {
        return new MemoryDriverScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static DriverScheduleStore newCachedDriverScheduleStore(DriverScheduleStore inner, int ttl, Clock clock) {
        return new CachedDriverScheduleStore(inner, Caches.<DriverSchedule>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<DriverSchedule> findDriverSchedules(DriverScheduleStore store, DriverScheduleQuery query) {
        return query.apply(store.list());
    }
}
