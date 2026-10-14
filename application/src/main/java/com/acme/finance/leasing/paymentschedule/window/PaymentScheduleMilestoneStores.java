package com.acme.finance.leasing.paymentschedule.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PaymentScheduleMilestoneStores {
    private PaymentScheduleMilestoneStores() {}

    public static PaymentScheduleMilestoneStore newMemoryPaymentScheduleMilestoneStore() {
        return new MemoryPaymentScheduleMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static PaymentScheduleMilestoneStore newCachedPaymentScheduleMilestoneStore(PaymentScheduleMilestoneStore inner, int ttl, Clock clock) {
        return new CachedPaymentScheduleMilestoneStore(
                inner,
                Caches.<PaymentScheduleMilestone>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PaymentScheduleMilestone> findPaymentScheduleMilestones(PaymentScheduleMilestoneStore store, PaymentScheduleMilestoneQuery query) {
        return query.apply(store.list());
    }
}
