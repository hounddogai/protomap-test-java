package com.acme.finance.spendctl.approvalchain.chainprofile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryApprovalChainAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        ApprovalChainAgreementStore store = ApprovalChainAgreementStores.newMemoryApprovalChainAgreementStore();
        ApprovalChainAgreement item = ApprovalChainAgreements.newApprovalChainAgreement("code-751", "name-234");
        store.save(item);
        ApprovalChainAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
