package com.acme.finance.taxops.filing.filingentry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingSnapshotStore store = FilingSnapshotStores.newMemoryFilingSnapshotStore();
        FilingSnapshot item = FilingSnapshots.newFilingSnapshot("code-596", "label-61");
        store.save(item);
        FilingSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
