package com.acme.finance.leasing.paymentschedule.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PaymentScheduleCheckpointStores {
    private PaymentScheduleCheckpointStores() {}

    public static PaymentScheduleCheckpointStore newMemoryPaymentScheduleCheckpointStore() {
        return new MemoryPaymentScheduleCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static PaymentScheduleCheckpointStore newCachedPaymentScheduleCheckpointStore(PaymentScheduleCheckpointStore inner, int ttl, Clock clock) {
        return new CachedPaymentScheduleCheckpointStore(
                inner,
                Caches.<PaymentScheduleCheckpoint>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PaymentScheduleCheckpoint> findPaymentScheduleCheckpoints(PaymentScheduleCheckpointStore store, PaymentScheduleCheckpointQuery query) {
        return query.apply(store.list());
    }
}
