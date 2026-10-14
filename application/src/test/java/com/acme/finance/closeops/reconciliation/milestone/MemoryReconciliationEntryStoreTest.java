package com.acme.finance.closeops.reconciliation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReconciliationEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        ReconciliationEntryStore store = ReconciliationEntryStores.newMemoryReconciliationEntryStore();
        ReconciliationEntry item = ReconciliationEntries.newReconciliationEntry("code-916", "label-652");
        store.save(item);
        ReconciliationEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
