package com.acme.finance.spendctl.approvalchain.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryApprovalChainNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        ApprovalChainNoticeStore store = ApprovalChainNoticeStores.newMemoryApprovalChainNoticeStore();
        ApprovalChainNotice item = ApprovalChainNotices.newApprovalChainNotice("code-121", "name-146");
        store.save(item);
        ApprovalChainNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
