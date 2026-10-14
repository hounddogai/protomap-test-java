package com.acme.finance.investor.commitment.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingCommitmentSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingCommitmentSnapshotStore store = PendingCommitmentSnapshotStores.newMemoryPendingCommitmentSnapshotStore();
        PendingCommitmentSnapshot item = PendingCommitmentSnapshots.newPendingCommitmentSnapshot("code-885", "title-691");
        store.save(item);
        PendingCommitmentSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
