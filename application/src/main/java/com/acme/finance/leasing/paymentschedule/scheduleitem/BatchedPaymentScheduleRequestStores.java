package com.acme.finance.leasing.paymentschedule.scheduleitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedPaymentScheduleRequestStores {
    private BatchedPaymentScheduleRequestStores() {}

    public static BatchedPaymentScheduleRequestStore newMemoryBatchedPaymentScheduleRequestStore() {
        return new MemoryBatchedPaymentScheduleRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedPaymentScheduleRequestStore newCachedBatchedPaymentScheduleRequestStore(BatchedPaymentScheduleRequestStore inner, int ttl, Clock clock) {
        return new CachedBatchedPaymentScheduleRequestStore(
                inner,
                Caches.<BatchedPaymentScheduleRequest>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<BatchedPaymentScheduleRequest> findBatchedPaymentScheduleRequests(BatchedPaymentScheduleRequestStore store, BatchedPaymentScheduleRequestQuery query) {
        return query.apply(store.list());
    }
}
