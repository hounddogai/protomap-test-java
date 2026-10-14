package com.acme.finance.spendctl.approvalchain.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledApprovalChainOverrideTest {
    @Test
    void startsInNew() {
        ScheduledApprovalChainOverride item = ScheduledApprovalChainOverrides.newScheduledApprovalChainOverride("code-251", "label-596");
        assertEquals(ScheduledApprovalChainOverrideStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        ScheduledApprovalChainOverride item = ScheduledApprovalChainOverrides.newScheduledApprovalChainOverride("code-251", "label-596");
        try {
            item.moveTo(ScheduledApprovalChainOverrideStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledApprovalChainOverrideStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ScheduledApprovalChainOverride item = ScheduledApprovalChainOverrides.newScheduledApprovalChainOverride("code-251", "label-596");
        item.setStatus(ScheduledApprovalChainOverrideStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledApprovalChainOverrideStatus.NEW), "move");
    }
}
