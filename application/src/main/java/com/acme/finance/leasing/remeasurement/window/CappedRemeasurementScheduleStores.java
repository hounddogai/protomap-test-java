package com.acme.finance.leasing.remeasurement.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedRemeasurementScheduleStores {
    private CappedRemeasurementScheduleStores() {}

    public static CappedRemeasurementScheduleStore newMemoryCappedRemeasurementScheduleStore() {
        return new MemoryCappedRemeasurementScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedRemeasurementScheduleStore newCachedCappedRemeasurementScheduleStore(CappedRemeasurementScheduleStore inner, int ttl, Clock clock) {
        return new CachedCappedRemeasurementScheduleStore(
                inner,
                Caches.<CappedRemeasurementSchedule>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<CappedRemeasurementSchedule> findCappedRemeasurementSchedules(CappedRemeasurementScheduleStore store, CappedRemeasurementScheduleQuery query) {
        return query.apply(store.list());
    }
}
