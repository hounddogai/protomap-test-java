package com.acme.finance.spendctl.approvalchain.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainCycleTest {
    @Test
    void startsInDraft() {
        ApprovalChainCycle item = ApprovalChainCycles.newApprovalChainCycle("code-23", "label-973");
        assertEquals(ApprovalChainCycleStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        ApprovalChainCycle item = ApprovalChainCycles.newApprovalChainCycle("code-23", "label-973");
        try {
            item.moveTo(ApprovalChainCycleStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainCycleStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ApprovalChainCycle item = ApprovalChainCycles.newApprovalChainCycle("code-23", "label-973");
        item.setStatus(ApprovalChainCycleStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainCycleStatus.DRAFT), "move");
    }
}
