package com.acme.finance.closeops.periodclose.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PeriodCloseScheduleStores {
    private PeriodCloseScheduleStores() {}

    public static PeriodCloseScheduleStore newMemoryPeriodCloseScheduleStore() {
        return new MemoryPeriodCloseScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static PeriodCloseScheduleStore newCachedPeriodCloseScheduleStore(PeriodCloseScheduleStore inner, int ttl, Clock clock) {
        return new CachedPeriodCloseScheduleStore(inner, Caches.<PeriodCloseSchedule>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<PeriodCloseSchedule> findPeriodCloseSchedules(PeriodCloseScheduleStore store, PeriodCloseScheduleQuery query) {
        return query.apply(store.list());
    }
}
