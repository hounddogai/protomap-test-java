package com.acme.finance.leasing.paymentschedule.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingPaymentScheduleTargetStores {
    private PendingPaymentScheduleTargetStores() {}

    public static PendingPaymentScheduleTargetStore newMemoryPendingPaymentScheduleTargetStore() {
        return new MemoryPendingPaymentScheduleTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingPaymentScheduleTargetStore newCachedPendingPaymentScheduleTargetStore(PendingPaymentScheduleTargetStore inner, int ttl, Clock clock) {
        return new CachedPendingPaymentScheduleTargetStore(
                inner,
                Caches.<PendingPaymentScheduleTarget>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PendingPaymentScheduleTarget> findPendingPaymentScheduleTargets(PendingPaymentScheduleTargetStore store, PendingPaymentScheduleTargetQuery query) {
        return query.apply(store.list());
    }
}
