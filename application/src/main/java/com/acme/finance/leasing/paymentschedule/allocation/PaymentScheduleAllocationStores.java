package com.acme.finance.leasing.paymentschedule.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PaymentScheduleAllocationStores {
    private PaymentScheduleAllocationStores() {}

    public static PaymentScheduleAllocationStore newMemoryPaymentScheduleAllocationStore() {
        return new MemoryPaymentScheduleAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static PaymentScheduleAllocationStore newCachedPaymentScheduleAllocationStore(PaymentScheduleAllocationStore inner, int ttl, Clock clock) {
        return new CachedPaymentScheduleAllocationStore(
                inner,
                Caches.<PaymentScheduleAllocation>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PaymentScheduleAllocation> findPaymentScheduleAllocations(PaymentScheduleAllocationStore store, PaymentScheduleAllocationQuery query) {
        return query.apply(store.list());
    }
}
