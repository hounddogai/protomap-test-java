package com.acme.finance.investor.commitment.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCommitmentEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        CommitmentEntryStore store = CommitmentEntryStores.newMemoryCommitmentEntryStore();
        CommitmentEntry item = CommitmentEntries.newCommitmentEntry("code-469", "label-992");
        store.save(item);
        CommitmentEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
