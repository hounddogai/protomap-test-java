package com.acme.finance.spendctl.approvalchain.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryApprovalChainQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        ApprovalChainQuotaStore store = ApprovalChainQuotaStores.newMemoryApprovalChainQuotaStore();
        ApprovalChainQuota item = ApprovalChainQuotas.newApprovalChainQuota("code-343", "title-571");
        store.save(item);
        ApprovalChainQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
