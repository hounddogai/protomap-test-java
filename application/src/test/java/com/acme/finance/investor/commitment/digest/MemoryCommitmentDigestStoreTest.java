package com.acme.finance.investor.commitment.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCommitmentDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        CommitmentDigestStore store = CommitmentDigestStores.newMemoryCommitmentDigestStore();
        CommitmentDigest item = CommitmentDigests.newCommitmentDigest("code-53", "title-770");
        store.save(item);
        CommitmentDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
