package com.acme.finance.spendctl.approvalchain.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryApprovalChainTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        ApprovalChainTemplateStore store = ApprovalChainTemplateStores.newMemoryApprovalChainTemplateStore();
        ApprovalChainTemplate item = ApprovalChainTemplates.newApprovalChainTemplate("code-49", "name-970");
        store.save(item);
        ApprovalChainTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
