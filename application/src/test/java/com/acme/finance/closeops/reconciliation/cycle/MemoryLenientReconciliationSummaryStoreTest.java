package com.acme.finance.closeops.reconciliation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientReconciliationSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientReconciliationSummaryStore store = LenientReconciliationSummaryStores.newMemoryLenientReconciliationSummaryStore();
        LenientReconciliationSummary item = LenientReconciliationSummaries.newLenientReconciliationSummary("code-568", "label-654");
        store.save(item);
        LenientReconciliationSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
