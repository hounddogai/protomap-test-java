package com.acme.finance.fpna.planversion.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PlanVersionRecordStores {
    private PlanVersionRecordStores() {}

    public static PlanVersionRecordStore newMemoryPlanVersionRecordStore() {
        return new MemoryPlanVersionRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static PlanVersionRecordStore newCachedPlanVersionRecordStore(PlanVersionRecordStore inner, int ttl, Clock clock) {
        return new CachedPlanVersionRecordStore(inner, Caches.<PlanVersionRecord>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<PlanVersionRecord> findPlanVersionRecords(PlanVersionRecordStore store, PlanVersionRecordQuery query) {
        return query.apply(store.list());
    }
}
