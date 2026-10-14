package com.acme.finance.leasing.paymentschedule.scheduleslot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalPaymentSchedulePreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalPaymentSchedulePreferenceStore store = RegionalPaymentSchedulePreferenceStores.newMemoryRegionalPaymentSchedulePreferenceStore();
        RegionalPaymentSchedulePreference item = RegionalPaymentSchedulePreferences.newRegionalPaymentSchedulePreference("code-451", "title-415");
        store.save(item);
        RegionalPaymentSchedulePreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
