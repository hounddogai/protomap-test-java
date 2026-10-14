package com.acme.finance.leasing.renewal.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingRenewalMilestoneTest {
    @Test
    void startsInNew() {
        RollingRenewalMilestone item = RollingRenewalMilestones.newRollingRenewalMilestone("code-570", "name-351");
        assertEquals(RollingRenewalMilestoneStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        RollingRenewalMilestone item = RollingRenewalMilestones.newRollingRenewalMilestone("code-570", "name-351");
        try {
            item.moveTo(RollingRenewalMilestoneStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingRenewalMilestoneStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        RollingRenewalMilestone item = RollingRenewalMilestones.newRollingRenewalMilestone("code-570", "name-351");
        item.setStatus(RollingRenewalMilestoneStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingRenewalMilestoneStatus.NEW), "move");
    }
}
