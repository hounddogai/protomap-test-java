package com.acme.finance.leasing.renewal.renewalschedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictRenewalScheduleStores {
    private StrictRenewalScheduleStores() {}

    public static StrictRenewalScheduleStore newMemoryStrictRenewalScheduleStore() {
        return new MemoryStrictRenewalScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictRenewalScheduleStore newCachedStrictRenewalScheduleStore(StrictRenewalScheduleStore inner, int ttl, Clock clock) {
        return new CachedStrictRenewalScheduleStore(
                inner,
                Caches.<StrictRenewalSchedule>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<StrictRenewalSchedule> findStrictRenewalSchedules(StrictRenewalScheduleStore store, StrictRenewalScheduleQuery query) {
        return query.apply(store.list());
    }
}
