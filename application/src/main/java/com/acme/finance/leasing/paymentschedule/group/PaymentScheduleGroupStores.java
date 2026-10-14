package com.acme.finance.leasing.paymentschedule.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PaymentScheduleGroupStores {
    private PaymentScheduleGroupStores() {}

    public static PaymentScheduleGroupStore newMemoryPaymentScheduleGroupStore() {
        return new MemoryPaymentScheduleGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static PaymentScheduleGroupStore newCachedPaymentScheduleGroupStore(PaymentScheduleGroupStore inner, int ttl, Clock clock) {
        return new CachedPaymentScheduleGroupStore(
                inner,
                Caches.<PaymentScheduleGroup>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PaymentScheduleGroup> findPaymentScheduleGroups(PaymentScheduleGroupStore store, PaymentScheduleGroupQuery query) {
        return query.apply(store.list());
    }
}
