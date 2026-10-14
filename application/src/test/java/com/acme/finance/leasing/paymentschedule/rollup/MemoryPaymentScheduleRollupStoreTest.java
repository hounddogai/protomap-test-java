package com.acme.finance.leasing.paymentschedule.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPaymentScheduleRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        PaymentScheduleRollupStore store = PaymentScheduleRollupStores.newMemoryPaymentScheduleRollupStore();
        PaymentScheduleRollup item = PaymentScheduleRollups.newPaymentScheduleRollup("code-700", "title-799");
        store.save(item);
        PaymentScheduleRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
