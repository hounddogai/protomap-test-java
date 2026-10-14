package com.acme.finance.leasing.renewal.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RenewalScheduleStores {
    private RenewalScheduleStores() {}

    public static RenewalScheduleStore newMemoryRenewalScheduleStore() {
        return new MemoryRenewalScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static RenewalScheduleStore newCachedRenewalScheduleStore(RenewalScheduleStore inner, int ttl, Clock clock) {
        return new CachedRenewalScheduleStore(inner, Caches.<RenewalSchedule>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<RenewalSchedule> findRenewalSchedules(RenewalScheduleStore store, RenewalScheduleQuery query) {
        return query.apply(store.list());
    }
}
