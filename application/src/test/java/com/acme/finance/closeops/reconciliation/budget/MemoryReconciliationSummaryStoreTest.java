package com.acme.finance.closeops.reconciliation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReconciliationSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        ReconciliationSummaryStore store = ReconciliationSummaryStores.newMemoryReconciliationSummaryStore();
        ReconciliationSummary item = ReconciliationSummaries.newReconciliationSummary("code-739", "name-628");
        store.save(item);
        ReconciliationSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
