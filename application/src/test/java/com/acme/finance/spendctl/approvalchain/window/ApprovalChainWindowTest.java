package com.acme.finance.spendctl.approvalchain.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainWindowTest {
    @Test
    void startsInIdle() {
        ApprovalChainWindow item = ApprovalChainWindows.newApprovalChainWindow("code-975", "label-43");
        assertEquals(ApprovalChainWindowStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        ApprovalChainWindow item = ApprovalChainWindows.newApprovalChainWindow("code-975", "label-43");
        try {
            item.moveTo(ApprovalChainWindowStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainWindowStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ApprovalChainWindow item = ApprovalChainWindows.newApprovalChainWindow("code-975", "label-43");
        item.setStatus(ApprovalChainWindowStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainWindowStatus.IDLE), "move");
    }
}
