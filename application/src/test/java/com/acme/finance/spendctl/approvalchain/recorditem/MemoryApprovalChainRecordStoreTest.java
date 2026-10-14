package com.acme.finance.spendctl.approvalchain.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryApprovalChainRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        ApprovalChainRecordStore store = ApprovalChainRecordStores.newMemoryApprovalChainRecordStore();
        ApprovalChainRecord item = ApprovalChainRecords.newApprovalChainRecord("code-133", "name-481");
        store.save(item);
        ApprovalChainRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
