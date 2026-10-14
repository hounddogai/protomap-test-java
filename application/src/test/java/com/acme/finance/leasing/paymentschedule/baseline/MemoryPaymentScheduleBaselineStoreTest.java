package com.acme.finance.leasing.paymentschedule.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPaymentScheduleBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        PaymentScheduleBaselineStore store = PaymentScheduleBaselineStores.newMemoryPaymentScheduleBaselineStore();
        PaymentScheduleBaseline item = PaymentScheduleBaselines.newPaymentScheduleBaseline("code-768", "name-347");
        store.save(item);
        PaymentScheduleBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
