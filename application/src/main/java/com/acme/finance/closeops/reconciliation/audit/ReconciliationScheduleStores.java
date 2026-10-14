package com.acme.finance.closeops.reconciliation.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReconciliationScheduleStores {
    private ReconciliationScheduleStores() {}

    public static ReconciliationScheduleStore newMemoryReconciliationScheduleStore() {
        return new MemoryReconciliationScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReconciliationScheduleStore newCachedReconciliationScheduleStore(ReconciliationScheduleStore inner, int ttl, Clock clock) {
        return new CachedReconciliationScheduleStore(
                inner,
                Caches.<ReconciliationSchedule>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ReconciliationSchedule> findReconciliationSchedules(ReconciliationScheduleStore store, ReconciliationScheduleQuery query) {
        return query.apply(store.list());
    }
}
