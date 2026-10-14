package com.acme.finance.credit.creditline.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCreditLineSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        CreditLineSnapshotStore store = CreditLineSnapshotStores.newMemoryCreditLineSnapshotStore();
        CreditLineSnapshot item = CreditLineSnapshots.newCreditLineSnapshot("code-355", "name-960");
        store.save(item);
        CreditLineSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
