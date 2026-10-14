package com.acme.finance.leasing.renewal.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedRenewalScheduleStores {
    private BatchedRenewalScheduleStores() {}

    public static BatchedRenewalScheduleStore newMemoryBatchedRenewalScheduleStore() {
        return new MemoryBatchedRenewalScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedRenewalScheduleStore newCachedBatchedRenewalScheduleStore(BatchedRenewalScheduleStore inner, int ttl, Clock clock) {
        return new CachedBatchedRenewalScheduleStore(
                inner,
                Caches.<BatchedRenewalSchedule>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<BatchedRenewalSchedule> findBatchedRenewalSchedules(BatchedRenewalScheduleStore store, BatchedRenewalScheduleQuery query) {
        return query.apply(store.list());
    }
}
