package com.acme.finance.leasing.paymentschedule.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPaymentScheduleWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        PaymentScheduleWindowStore store = PaymentScheduleWindowStores.newMemoryPaymentScheduleWindowStore();
        PaymentScheduleWindow item = PaymentScheduleWindows.newPaymentScheduleWindow("code-381", "name-774");
        store.save(item);
        PaymentScheduleWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
