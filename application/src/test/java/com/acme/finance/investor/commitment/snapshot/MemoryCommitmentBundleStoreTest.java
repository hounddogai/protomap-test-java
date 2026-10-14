package com.acme.finance.investor.commitment.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCommitmentBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        CommitmentBundleStore store = CommitmentBundleStores.newMemoryCommitmentBundleStore();
        CommitmentBundle item = CommitmentBundles.newCommitmentBundle("code-988", "name-832");
        store.save(item);
        CommitmentBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
