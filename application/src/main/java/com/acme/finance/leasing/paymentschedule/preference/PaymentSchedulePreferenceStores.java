package com.acme.finance.leasing.paymentschedule.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PaymentSchedulePreferenceStores {
    private PaymentSchedulePreferenceStores() {}

    public static PaymentSchedulePreferenceStore newMemoryPaymentSchedulePreferenceStore() {
        return new MemoryPaymentSchedulePreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static PaymentSchedulePreferenceStore newCachedPaymentSchedulePreferenceStore(PaymentSchedulePreferenceStore inner, int ttl, Clock clock) {
        return new CachedPaymentSchedulePreferenceStore(
                inner,
                Caches.<PaymentSchedulePreference>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PaymentSchedulePreference> findPaymentSchedulePreferences(PaymentSchedulePreferenceStore store, PaymentSchedulePreferenceQuery query) {
        return query.apply(store.list());
    }
}
