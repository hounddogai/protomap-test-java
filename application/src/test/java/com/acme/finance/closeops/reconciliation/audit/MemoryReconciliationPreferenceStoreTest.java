package com.acme.finance.closeops.reconciliation.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReconciliationPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        ReconciliationPreferenceStore store = ReconciliationPreferenceStores.newMemoryReconciliationPreferenceStore();
        ReconciliationPreference item = ReconciliationPreferences.newReconciliationPreference("code-859", "name-698");
        store.save(item);
        ReconciliationPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
