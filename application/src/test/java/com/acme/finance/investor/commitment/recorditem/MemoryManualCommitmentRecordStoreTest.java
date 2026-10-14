package com.acme.finance.investor.commitment.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualCommitmentRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualCommitmentRecordStore store = ManualCommitmentRecordStores.newMemoryManualCommitmentRecordStore();
        ManualCommitmentRecord item = ManualCommitmentRecords.newManualCommitmentRecord("code-947", "label-410");
        store.save(item);
        ManualCommitmentRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
