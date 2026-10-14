package com.acme.finance.spendctl.approvalchain.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainGroupTest {
    @Test
    void startsInNew() {
        ApprovalChainGroup item = ApprovalChainGroups.newApprovalChainGroup("code-933", "title-193");
        assertEquals(ApprovalChainGroupStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        ApprovalChainGroup item = ApprovalChainGroups.newApprovalChainGroup("code-933", "title-193");
        try {
            item.moveTo(ApprovalChainGroupStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainGroupStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ApprovalChainGroup item = ApprovalChainGroups.newApprovalChainGroup("code-933", "title-193");
        item.setStatus(ApprovalChainGroupStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainGroupStatus.NEW), "move");
    }
}
