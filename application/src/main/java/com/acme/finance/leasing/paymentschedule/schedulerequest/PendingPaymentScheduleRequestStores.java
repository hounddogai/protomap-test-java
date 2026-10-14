package com.acme.finance.leasing.paymentschedule.schedulerequest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingPaymentScheduleRequestStores {
    private PendingPaymentScheduleRequestStores() {}

    public static PendingPaymentScheduleRequestStore newMemoryPendingPaymentScheduleRequestStore() {
        return new MemoryPendingPaymentScheduleRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingPaymentScheduleRequestStore newCachedPendingPaymentScheduleRequestStore(PendingPaymentScheduleRequestStore inner, int ttl, Clock clock) {
        return new CachedPendingPaymentScheduleRequestStore(
                inner,
                Caches.<PendingPaymentScheduleRequest>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PendingPaymentScheduleRequest> findPendingPaymentScheduleRequests(PendingPaymentScheduleRequestStore store, PendingPaymentScheduleRequestQuery query) {
        return query.apply(store.list());
    }
}
