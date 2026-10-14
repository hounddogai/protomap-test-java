package com.acme.finance.regreport.filing.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingScheduleStores {
    private FilingScheduleStores() {}

    public static FilingScheduleStore newMemoryFilingScheduleStore() {
        return new MemoryFilingScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingScheduleStore newCachedFilingScheduleStore(FilingScheduleStore inner, int ttl, Clock clock) {
        return new CachedFilingScheduleStore(inner, Caches.<FilingSchedule>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<FilingSchedule> findFilingSchedules(FilingScheduleStore store, FilingScheduleQuery query) {
        return query.apply(store.list());
    }
}
