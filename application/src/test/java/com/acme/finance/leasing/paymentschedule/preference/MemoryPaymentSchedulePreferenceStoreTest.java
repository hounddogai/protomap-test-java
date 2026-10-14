package com.acme.finance.leasing.paymentschedule.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPaymentSchedulePreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        PaymentSchedulePreferenceStore store = PaymentSchedulePreferenceStores.newMemoryPaymentSchedulePreferenceStore();
        PaymentSchedulePreference item = PaymentSchedulePreferences.newPaymentSchedulePreference("code-525", "title-379");
        store.save(item);
        PaymentSchedulePreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
