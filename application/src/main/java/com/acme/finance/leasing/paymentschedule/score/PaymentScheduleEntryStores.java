package com.acme.finance.leasing.paymentschedule.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PaymentScheduleEntryStores {
    private PaymentScheduleEntryStores() {}

    public static PaymentScheduleEntryStore newMemoryPaymentScheduleEntryStore() {
        return new MemoryPaymentScheduleEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static PaymentScheduleEntryStore newCachedPaymentScheduleEntryStore(PaymentScheduleEntryStore inner, int ttl, Clock clock) {
        return new CachedPaymentScheduleEntryStore(
                inner,
                Caches.<PaymentScheduleEntry>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PaymentScheduleEntry> findPaymentScheduleEntries(PaymentScheduleEntryStore store, PaymentScheduleEntryQuery query) {
        return query.apply(store.list());
    }
}
