package com.acme.finance.closeops.reconciliation.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientReconciliationPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientReconciliationPreferenceStore store = LenientReconciliationPreferenceStores.newMemoryLenientReconciliationPreferenceStore();
        LenientReconciliationPreference item = LenientReconciliationPreferences.newLenientReconciliationPreference("code-324", "name-480");
        store.save(item);
        LenientReconciliationPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
