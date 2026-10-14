package com.acme.finance.closeops.reconciliation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReconciliationExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        ReconciliationExceptionStore store = ReconciliationExceptionStores.newMemoryReconciliationExceptionStore();
        ReconciliationException item = ReconciliationExceptions.newReconciliationException("code-308", "label-89");
        store.save(item);
        ReconciliationException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
