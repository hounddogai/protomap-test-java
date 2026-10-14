package com.acme.finance.investor.commitment.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCommitmentClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        CommitmentClaimStore store = CommitmentClaimStores.newMemoryCommitmentClaimStore();
        CommitmentClaim item = CommitmentClaims.newCommitmentClaim("code-771", "title-457");
        store.save(item);
        CommitmentClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
