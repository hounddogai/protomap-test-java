package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictReconciliationWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictReconciliationWindowStore store = StrictReconciliationWindowStores.newMemoryStrictReconciliationWindowStore();
        StrictReconciliationWindow item = StrictReconciliationWindows.newStrictReconciliationWindow("code-452", "title-702");
        store.save(item);
        StrictReconciliationWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
