package com.acme.finance.spendctl.approvalchain.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveApprovalChainThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveApprovalChainThresholdStore store = AdaptiveApprovalChainThresholdStores.newMemoryAdaptiveApprovalChainThresholdStore();
        AdaptiveApprovalChainThreshold item = AdaptiveApprovalChainThresholds.newAdaptiveApprovalChainThreshold("code-659", "name-978");
        store.save(item);
        AdaptiveApprovalChainThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
