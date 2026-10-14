package com.acme.finance.leasing.paymentschedule.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PaymentScheduleWindowStores {
    private PaymentScheduleWindowStores() {}

    public static PaymentScheduleWindowStore newMemoryPaymentScheduleWindowStore() {
        return new MemoryPaymentScheduleWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static PaymentScheduleWindowStore newCachedPaymentScheduleWindowStore(PaymentScheduleWindowStore inner, int ttl, Clock clock) {
        return new CachedPaymentScheduleWindowStore(
                inner,
                Caches.<PaymentScheduleWindow>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PaymentScheduleWindow> findPaymentScheduleWindows(PaymentScheduleWindowStore store, PaymentScheduleWindowQuery query) {
        return query.apply(store.list());
    }
}
