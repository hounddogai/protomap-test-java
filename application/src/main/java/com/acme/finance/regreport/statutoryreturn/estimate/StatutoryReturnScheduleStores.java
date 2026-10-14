package com.acme.finance.regreport.statutoryreturn.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StatutoryReturnScheduleStores {
    private StatutoryReturnScheduleStores() {}

    public static StatutoryReturnScheduleStore newMemoryStatutoryReturnScheduleStore() {
        return new MemoryStatutoryReturnScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static StatutoryReturnScheduleStore newCachedStatutoryReturnScheduleStore(StatutoryReturnScheduleStore inner, int ttl, Clock clock) {
        return new CachedStatutoryReturnScheduleStore(
                inner,
                Caches.<StatutoryReturnSchedule>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<StatutoryReturnSchedule> findStatutoryReturnSchedules(StatutoryReturnScheduleStore store, StatutoryReturnScheduleQuery query) {
        return query.apply(store.list());
    }
}
