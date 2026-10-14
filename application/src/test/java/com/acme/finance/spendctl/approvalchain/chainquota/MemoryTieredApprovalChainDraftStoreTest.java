package com.acme.finance.spendctl.approvalchain.chainquota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredApprovalChainDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredApprovalChainDraftStore store = TieredApprovalChainDraftStores.newMemoryTieredApprovalChainDraftStore();
        TieredApprovalChainDraft item = TieredApprovalChainDrafts.newTieredApprovalChainDraft("code-854", "label-964");
        store.save(item);
        TieredApprovalChainDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
