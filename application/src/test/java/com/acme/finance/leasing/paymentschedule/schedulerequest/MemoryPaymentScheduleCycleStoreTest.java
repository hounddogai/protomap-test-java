package com.acme.finance.leasing.paymentschedule.schedulerequest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPaymentScheduleCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        PaymentScheduleCycleStore store = PaymentScheduleCycleStores.newMemoryPaymentScheduleCycleStore();
        PaymentScheduleCycle item = PaymentScheduleCycles.newPaymentScheduleCycle("code-274", "title-519");
        store.save(item);
        PaymentScheduleCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
