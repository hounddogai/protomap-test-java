package com.acme.finance.leasing.paymentschedule.scheduleslot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPaymentSchedulePlanStoreTest {
    @Test
    void findsWhatItSaved() {
        PaymentSchedulePlanStore store = PaymentSchedulePlanStores.newMemoryPaymentSchedulePlanStore();
        PaymentSchedulePlan item = PaymentSchedulePlans.newPaymentSchedulePlan("code-192", "name-984");
        store.save(item);
        PaymentSchedulePlan found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
