package com.acme.finance.leasing.paymentschedule.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PaymentScheduleAgreementStores {
    private PaymentScheduleAgreementStores() {}

    public static PaymentScheduleAgreementStore newMemoryPaymentScheduleAgreementStore() {
        return new MemoryPaymentScheduleAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static PaymentScheduleAgreementStore newCachedPaymentScheduleAgreementStore(PaymentScheduleAgreementStore inner, int ttl, Clock clock) {
        return new CachedPaymentScheduleAgreementStore(
                inner,
                Caches.<PaymentScheduleAgreement>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PaymentScheduleAgreement> findPaymentScheduleAgreements(PaymentScheduleAgreementStore store, PaymentScheduleAgreementQuery query) {
        return query.apply(store.list());
    }
}
