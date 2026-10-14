package com.acme.finance.leasing.paymentschedule.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedPaymentScheduleBatchStores {
    private BatchedPaymentScheduleBatchStores() {}

    public static BatchedPaymentScheduleBatchStore newMemoryBatchedPaymentScheduleBatchStore() {
        return new MemoryBatchedPaymentScheduleBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedPaymentScheduleBatchStore newCachedBatchedPaymentScheduleBatchStore(BatchedPaymentScheduleBatchStore inner, int ttl, Clock clock) {
        return new CachedBatchedPaymentScheduleBatchStore(
                inner,
                Caches.<BatchedPaymentScheduleBatch>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<BatchedPaymentScheduleBatch> findBatchedPaymentScheduleBatches(BatchedPaymentScheduleBatchStore store, BatchedPaymentScheduleBatchQuery query) {
        return query.apply(store.list());
    }
}
