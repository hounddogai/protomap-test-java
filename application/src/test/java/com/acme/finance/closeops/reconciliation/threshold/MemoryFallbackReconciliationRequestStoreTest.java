package com.acme.finance.closeops.reconciliation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackReconciliationRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackReconciliationRequestStore store = FallbackReconciliationRequestStores.newMemoryFallbackReconciliationRequestStore();
        FallbackReconciliationRequest item = FallbackReconciliationRequests.newFallbackReconciliationRequest("code-408", "title-358");
        store.save(item);
        FallbackReconciliationRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
