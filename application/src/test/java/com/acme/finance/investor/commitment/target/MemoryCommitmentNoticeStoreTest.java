package com.acme.finance.investor.commitment.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCommitmentNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        CommitmentNoticeStore store = CommitmentNoticeStores.newMemoryCommitmentNoticeStore();
        CommitmentNotice item = CommitmentNotices.newCommitmentNotice("code-540", "label-950");
        store.save(item);
        CommitmentNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
