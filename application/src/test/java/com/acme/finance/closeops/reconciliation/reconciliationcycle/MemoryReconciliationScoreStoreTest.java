package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReconciliationScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        ReconciliationScoreStore store = ReconciliationScoreStores.newMemoryReconciliationScoreStore();
        ReconciliationScore item = ReconciliationScores.newReconciliationScore("code-722", "name-628");
        store.save(item);
        ReconciliationScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
