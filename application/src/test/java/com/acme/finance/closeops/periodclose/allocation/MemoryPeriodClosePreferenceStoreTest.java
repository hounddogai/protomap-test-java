package com.acme.finance.closeops.periodclose.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPeriodClosePreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        PeriodClosePreferenceStore store = PeriodClosePreferenceStores.newMemoryPeriodClosePreferenceStore();
        PeriodClosePreference item = PeriodClosePreferences.newPeriodClosePreference("code-333", "label-699");
        store.save(item);
        PeriodClosePreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
