package com.acme.finance.leasing.paymentschedule.item;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PaymentScheduleItemStores {
    private PaymentScheduleItemStores() {}

    public static PaymentScheduleItemStore newMemoryPaymentScheduleItemStore() {
        return new MemoryPaymentScheduleItemStore(new HashMap<>(), new ArrayList<>());
    }

    public static PaymentScheduleItemStore newCachedPaymentScheduleItemStore(PaymentScheduleItemStore inner, int ttl, Clock clock) {
        return new CachedPaymentScheduleItemStore(inner, Caches.<PaymentScheduleItem>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<PaymentScheduleItem> findPaymentScheduleItems(PaymentScheduleItemStore store, PaymentScheduleItemQuery query) {
        return query.apply(store.list());
    }
}
