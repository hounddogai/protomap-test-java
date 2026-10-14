package com.acme.finance.investor.commitment.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCommitmentRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        CommitmentRecordStore store = CommitmentRecordStores.newMemoryCommitmentRecordStore();
        CommitmentRecord item = CommitmentRecords.newCommitmentRecord("code-433", "name-559");
        store.save(item);
        CommitmentRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
