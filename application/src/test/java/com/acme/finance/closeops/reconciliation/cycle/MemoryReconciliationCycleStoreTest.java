package com.acme.finance.closeops.reconciliation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReconciliationCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        ReconciliationCycleStore store = ReconciliationCycleStores.newMemoryReconciliationCycleStore();
        ReconciliationCycle item = ReconciliationCycles.newReconciliationCycle("code-382", "title-604");
        store.save(item);
        ReconciliationCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
