package com.acme.finance.revrec.billing.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBillingPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        BillingPreferenceStore store = BillingPreferenceStores.newMemoryBillingPreferenceStore();
        BillingPreference item = BillingPreferences.newBillingPreference("code-661", "label-157");
        store.save(item);
        BillingPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
