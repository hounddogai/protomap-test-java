package com.acme.finance.investor.commitment.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCommitmentAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        CommitmentAgreementStore store = CommitmentAgreementStores.newMemoryCommitmentAgreementStore();
        CommitmentAgreement item = CommitmentAgreements.newCommitmentAgreement("code-277", "label-200");
        store.save(item);
        CommitmentAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
