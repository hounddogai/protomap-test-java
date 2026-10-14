package com.acme.finance.revrec.schedule.pendingschedulebatch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedScheduleClaimStores {
    private BatchedScheduleClaimStores() {}

    public static BatchedScheduleClaimStore newMemoryBatchedScheduleClaimStore() {
        return new MemoryBatchedScheduleClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedScheduleClaimStore newCachedBatchedScheduleClaimStore(BatchedScheduleClaimStore inner, int ttl, Clock clock) {
        return new CachedBatchedScheduleClaimStore(
                inner,
                Caches.<BatchedScheduleClaim>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<BatchedScheduleClaim> findBatchedScheduleClaims(BatchedScheduleClaimStore store, BatchedScheduleClaimQuery query) {
        return query.apply(store.list());
    }
}
