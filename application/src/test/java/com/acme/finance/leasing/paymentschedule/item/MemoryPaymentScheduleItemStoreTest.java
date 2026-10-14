package com.acme.finance.leasing.paymentschedule.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPaymentScheduleItemStoreTest {
    @Test
    void findsWhatItSaved() {
        PaymentScheduleItemStore store = PaymentScheduleItemStores.newMemoryPaymentScheduleItemStore();
        PaymentScheduleItem item = PaymentScheduleItems.newPaymentScheduleItem("code-323", "name-623");
        store.save(item);
        PaymentScheduleItem found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
