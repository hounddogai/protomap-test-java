package com.acme.finance.investor.commitment.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCommitmentTierStoreTest {
    @Test
    void findsWhatItSaved() {
        CommitmentTierStore store = CommitmentTierStores.newMemoryCommitmentTierStore();
        CommitmentTier item = CommitmentTiers.newCommitmentTier("code-70", "label-699");
        store.save(item);
        CommitmentTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
