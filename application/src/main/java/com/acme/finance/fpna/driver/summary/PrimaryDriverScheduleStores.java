package com.acme.finance.fpna.driver.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryDriverScheduleStores {
    private PrimaryDriverScheduleStores() {}

    public static PrimaryDriverScheduleStore newMemoryPrimaryDriverScheduleStore() {
        return new MemoryPrimaryDriverScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryDriverScheduleStore newCachedPrimaryDriverScheduleStore(PrimaryDriverScheduleStore inner, int ttl, Clock clock) {
        return new CachedPrimaryDriverScheduleStore(
                inner,
                Caches.<PrimaryDriverSchedule>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryDriverSchedule> findPrimaryDriverSchedules(PrimaryDriverScheduleStore store, PrimaryDriverScheduleQuery query) {
        return query.apply(store.list());
    }
}
