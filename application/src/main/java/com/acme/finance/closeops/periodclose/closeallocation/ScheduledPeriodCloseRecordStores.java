package com.acme.finance.closeops.periodclose.closeallocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledPeriodCloseRecordStores {
    private ScheduledPeriodCloseRecordStores() {}

    public static ScheduledPeriodCloseRecordStore newMemoryScheduledPeriodCloseRecordStore() {
        return new MemoryScheduledPeriodCloseRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledPeriodCloseRecordStore newCachedScheduledPeriodCloseRecordStore(ScheduledPeriodCloseRecordStore inner, int ttl, Clock clock) {
        return new CachedScheduledPeriodCloseRecordStore(
                inner,
                Caches.<ScheduledPeriodCloseRecord>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledPeriodCloseRecord> findScheduledPeriodCloseRecords(ScheduledPeriodCloseRecordStore store, ScheduledPeriodCloseRecordQuery query) {
        return query.apply(store.list());
    }
}
