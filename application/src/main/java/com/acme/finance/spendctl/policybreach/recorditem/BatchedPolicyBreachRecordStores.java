package com.acme.finance.spendctl.policybreach.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedPolicyBreachRecordStores {
    private BatchedPolicyBreachRecordStores() {}

    public static BatchedPolicyBreachRecordStore newMemoryBatchedPolicyBreachRecordStore() {
        return new MemoryBatchedPolicyBreachRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedPolicyBreachRecordStore newCachedBatchedPolicyBreachRecordStore(BatchedPolicyBreachRecordStore inner, int ttl, Clock clock) {
        return new CachedBatchedPolicyBreachRecordStore(
                inner,
                Caches.<BatchedPolicyBreachRecord>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<BatchedPolicyBreachRecord> findBatchedPolicyBreachRecords(BatchedPolicyBreachRecordStore store, BatchedPolicyBreachRecordQuery query) {
        return query.apply(store.list());
    }
}
