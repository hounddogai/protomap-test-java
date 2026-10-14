package com.acme.finance.closeops.elimination.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryEliminationRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        EliminationRecordStore store = EliminationRecordStores.newMemoryEliminationRecordStore();
        EliminationRecord item = EliminationRecords.newEliminationRecord("code-433", "title-490");
        store.save(item);
        EliminationRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
