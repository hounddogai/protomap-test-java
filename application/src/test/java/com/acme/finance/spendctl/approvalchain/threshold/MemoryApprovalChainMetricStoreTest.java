package com.acme.finance.spendctl.approvalchain.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryApprovalChainMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        ApprovalChainMetricStore store = ApprovalChainMetricStores.newMemoryApprovalChainMetricStore();
        ApprovalChainMetric item = ApprovalChainMetrics.newApprovalChainMetric("code-868", "title-578");
        store.save(item);
        ApprovalChainMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
