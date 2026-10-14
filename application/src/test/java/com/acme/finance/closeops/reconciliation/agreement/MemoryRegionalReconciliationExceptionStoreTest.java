package com.acme.finance.closeops.reconciliation.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalReconciliationExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalReconciliationExceptionStore store = RegionalReconciliationExceptionStores.newMemoryRegionalReconciliationExceptionStore();
        RegionalReconciliationException item = RegionalReconciliationExceptions.newRegionalReconciliationException("code-133", "name-624");
        store.save(item);
        RegionalReconciliationException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
