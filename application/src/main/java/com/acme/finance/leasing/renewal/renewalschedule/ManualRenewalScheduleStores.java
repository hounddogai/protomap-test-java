package com.acme.finance.leasing.renewal.renewalschedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualRenewalScheduleStores {
    private ManualRenewalScheduleStores() {}

    public static ManualRenewalScheduleStore newMemoryManualRenewalScheduleStore() {
        return new MemoryManualRenewalScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualRenewalScheduleStore newCachedManualRenewalScheduleStore(ManualRenewalScheduleStore inner, int ttl, Clock clock) {
        return new CachedManualRenewalScheduleStore(
                inner,
                Caches.<ManualRenewalSchedule>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ManualRenewalSchedule> findManualRenewalSchedules(ManualRenewalScheduleStore store, ManualRenewalScheduleQuery query) {
        return query.apply(store.list());
    }
}
