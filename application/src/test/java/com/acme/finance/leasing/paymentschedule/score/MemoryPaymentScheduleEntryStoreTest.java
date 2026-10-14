package com.acme.finance.leasing.paymentschedule.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPaymentScheduleEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        PaymentScheduleEntryStore store = PaymentScheduleEntryStores.newMemoryPaymentScheduleEntryStore();
        PaymentScheduleEntry item = PaymentScheduleEntries.newPaymentScheduleEntry("code-35", "name-29");
        store.save(item);
        PaymentScheduleEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
