package com.acme.finance.spendctl.approvalchain.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredApprovalChainEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredApprovalChainEstimateStore store = TieredApprovalChainEstimateStores.newMemoryTieredApprovalChainEstimateStore();
        TieredApprovalChainEstimate item = TieredApprovalChainEstimates.newTieredApprovalChainEstimate("code-820", "title-865");
        store.save(item);
        TieredApprovalChainEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
