package com.acme.finance.spendctl.approvalchain.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyApprovalChainSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyApprovalChainSegmentStore store = LegacyApprovalChainSegmentStores.newMemoryLegacyApprovalChainSegmentStore();
        LegacyApprovalChainSegment item = LegacyApprovalChainSegments.newLegacyApprovalChainSegment("code-704", "label-272");
        store.save(item);
        LegacyApprovalChainSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
