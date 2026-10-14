package com.acme.finance.spendctl.approvalchain.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalApprovalChainAllocationTest {
    @Test
    void startsInPlanned() {
        GlobalApprovalChainAllocation item = GlobalApprovalChainAllocations.newGlobalApprovalChainAllocation("code-149", "title-248");
        assertEquals(GlobalApprovalChainAllocationStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        GlobalApprovalChainAllocation item = GlobalApprovalChainAllocations.newGlobalApprovalChainAllocation("code-149", "title-248");
        try {
            item.moveTo(GlobalApprovalChainAllocationStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalApprovalChainAllocationStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        GlobalApprovalChainAllocation item = GlobalApprovalChainAllocations.newGlobalApprovalChainAllocation("code-149", "title-248");
        item.setStatus(GlobalApprovalChainAllocationStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalApprovalChainAllocationStatus.PLANNED), "move");
    }
}
