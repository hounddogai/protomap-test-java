package com.acme.finance.taxops.provision.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ProvisionScheduleStores {
    private ProvisionScheduleStores() {}

    public static ProvisionScheduleStore newMemoryProvisionScheduleStore() {
        return new MemoryProvisionScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ProvisionScheduleStore newCachedProvisionScheduleStore(ProvisionScheduleStore inner, int ttl, Clock clock) {
        return new CachedProvisionScheduleStore(inner, Caches.<ProvisionSchedule>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<ProvisionSchedule> findProvisionSchedules(ProvisionScheduleStore store, ProvisionScheduleQuery query) {
        return query.apply(store.list());
    }
}
