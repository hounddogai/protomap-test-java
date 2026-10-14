package com.acme.finance.investor.commitment.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCommitmentScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        CommitmentScoreStore store = CommitmentScoreStores.newMemoryCommitmentScoreStore();
        CommitmentScore item = CommitmentScores.newCommitmentScore("code-605", "label-966");
        store.save(item);
        CommitmentScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
