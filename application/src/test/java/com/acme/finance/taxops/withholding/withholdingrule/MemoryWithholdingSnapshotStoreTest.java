package com.acme.finance.taxops.withholding.withholdingrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWithholdingSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        WithholdingSnapshotStore store = WithholdingSnapshotStores.newMemoryWithholdingSnapshotStore();
        WithholdingSnapshot item = WithholdingSnapshots.newWithholdingSnapshot("code-167", "title-79");
        store.save(item);
        WithholdingSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
