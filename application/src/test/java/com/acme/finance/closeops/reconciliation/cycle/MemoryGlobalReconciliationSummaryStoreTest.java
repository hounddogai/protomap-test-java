package com.acme.finance.closeops.reconciliation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalReconciliationSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalReconciliationSummaryStore store = GlobalReconciliationSummaryStores.newMemoryGlobalReconciliationSummaryStore();
        GlobalReconciliationSummary item = GlobalReconciliationSummaries.newGlobalReconciliationSummary("code-453", "title-131");
        store.save(item);
        GlobalReconciliationSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
