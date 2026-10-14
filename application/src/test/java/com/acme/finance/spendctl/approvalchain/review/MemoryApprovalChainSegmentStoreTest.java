package com.acme.finance.spendctl.approvalchain.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryApprovalChainSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        ApprovalChainSegmentStore store = ApprovalChainSegmentStores.newMemoryApprovalChainSegmentStore();
        ApprovalChainSegment item = ApprovalChainSegments.newApprovalChainSegment("code-181", "label-58");
        store.save(item);
        ApprovalChainSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
