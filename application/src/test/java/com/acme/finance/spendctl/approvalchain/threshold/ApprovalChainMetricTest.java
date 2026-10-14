package com.acme.finance.spendctl.approvalchain.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainMetricTest {
    @Test
    void startsInProposed() {
        ApprovalChainMetric item = ApprovalChainMetrics.newApprovalChainMetric("code-868", "title-578");
        assertEquals(ApprovalChainMetricStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        ApprovalChainMetric item = ApprovalChainMetrics.newApprovalChainMetric("code-868", "title-578");
        try {
            item.moveTo(ApprovalChainMetricStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainMetricStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ApprovalChainMetric item = ApprovalChainMetrics.newApprovalChainMetric("code-868", "title-578");
        item.setStatus(ApprovalChainMetricStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainMetricStatus.PROPOSED), "move");
    }
}
