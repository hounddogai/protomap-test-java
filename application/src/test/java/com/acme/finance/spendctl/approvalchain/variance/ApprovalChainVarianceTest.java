package com.acme.finance.spendctl.approvalchain.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainVarianceTest {
    @Test
    void startsInPlanned() {
        ApprovalChainVariance item = ApprovalChainVariances.newApprovalChainVariance("code-113", "name-277");
        assertEquals(ApprovalChainVarianceStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        ApprovalChainVariance item = ApprovalChainVariances.newApprovalChainVariance("code-113", "name-277");
        try {
            item.moveTo(ApprovalChainVarianceStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainVarianceStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ApprovalChainVariance item = ApprovalChainVariances.newApprovalChainVariance("code-113", "name-277");
        item.setStatus(ApprovalChainVarianceStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainVarianceStatus.PLANNED), "move");
    }
}
