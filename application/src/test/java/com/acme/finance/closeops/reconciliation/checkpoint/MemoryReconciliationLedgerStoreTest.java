package com.acme.finance.closeops.reconciliation.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReconciliationLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        ReconciliationLedgerStore store = ReconciliationLedgerStores.newMemoryReconciliationLedgerStore();
        ReconciliationLedger item = ReconciliationLedgers.newReconciliationLedger("code-157", "name-807");
        store.save(item);
        ReconciliationLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
