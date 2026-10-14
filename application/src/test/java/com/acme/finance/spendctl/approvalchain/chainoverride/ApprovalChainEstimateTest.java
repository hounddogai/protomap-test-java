package com.acme.finance.spendctl.approvalchain.chainoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainEstimateTest {
    @Test
    void startsInCreated() {
        ApprovalChainEstimate item = ApprovalChainEstimates.newApprovalChainEstimate("code-475", "title-573");
        assertEquals(ApprovalChainEstimateStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        ApprovalChainEstimate item = ApprovalChainEstimates.newApprovalChainEstimate("code-475", "title-573");
        try {
            item.moveTo(ApprovalChainEstimateStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainEstimateStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ApprovalChainEstimate item = ApprovalChainEstimates.newApprovalChainEstimate("code-475", "title-573");
        item.setStatus(ApprovalChainEstimateStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainEstimateStatus.CREATED), "move");
    }
}
