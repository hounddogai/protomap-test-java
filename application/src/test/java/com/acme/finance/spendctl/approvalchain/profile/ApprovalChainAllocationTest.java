package com.acme.finance.spendctl.approvalchain.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainAllocationTest {
    @Test
    void startsInProposed() {
        ApprovalChainAllocation item = ApprovalChainAllocations.newApprovalChainAllocation("code-106", "title-884");
        assertEquals(ApprovalChainAllocationStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        ApprovalChainAllocation item = ApprovalChainAllocations.newApprovalChainAllocation("code-106", "title-884");
        try {
            item.moveTo(ApprovalChainAllocationStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainAllocationStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ApprovalChainAllocation item = ApprovalChainAllocations.newApprovalChainAllocation("code-106", "title-884");
        item.setStatus(ApprovalChainAllocationStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainAllocationStatus.PROPOSED), "move");
    }
}
