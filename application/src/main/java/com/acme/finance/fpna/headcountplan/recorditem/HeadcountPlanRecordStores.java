package com.acme.finance.fpna.headcountplan.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class HeadcountPlanRecordStores {
    private HeadcountPlanRecordStores() {}

    public static HeadcountPlanRecordStore newMemoryHeadcountPlanRecordStore() {
        return new MemoryHeadcountPlanRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static HeadcountPlanRecordStore newCachedHeadcountPlanRecordStore(HeadcountPlanRecordStore inner, int ttl, Clock clock) {
        return new CachedHeadcountPlanRecordStore(
                inner,
                Caches.<HeadcountPlanRecord>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<HeadcountPlanRecord> findHeadcountPlanRecords(HeadcountPlanRecordStore store, HeadcountPlanRecordQuery query) {
        return query.apply(store.list());
    }
}
