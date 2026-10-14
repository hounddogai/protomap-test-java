package com.acme.finance.spendctl.approvalchain.chainquota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedApprovalChainSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedApprovalChainSummaryStore store = CappedApprovalChainSummaryStores.newMemoryCappedApprovalChainSummaryStore();
        CappedApprovalChainSummary item = CappedApprovalChainSummaries.newCappedApprovalChainSummary("code-174", "title-786");
        store.save(item);
        CappedApprovalChainSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
