package com.acme.finance.spendctl.approvalchain.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryApprovalChainBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        ApprovalChainBundleStore store = ApprovalChainBundleStores.newMemoryApprovalChainBundleStore();
        ApprovalChainBundle item = ApprovalChainBundles.newApprovalChainBundle("code-843", "label-243");
        store.save(item);
        ApprovalChainBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
