package com.acme.finance.taxops.taxreturn.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxReturnSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxReturnSnapshotStore store = TaxReturnSnapshotStores.newMemoryTaxReturnSnapshotStore();
        TaxReturnSnapshot item = TaxReturnSnapshots.newTaxReturnSnapshot("code-318", "name-900");
        store.save(item);
        TaxReturnSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
