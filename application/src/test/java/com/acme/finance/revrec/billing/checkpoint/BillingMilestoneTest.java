package com.acme.finance.revrec.billing.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingMilestoneTest {
    @Test
    void startsInIdle() {
        BillingMilestone item = BillingMilestones.newBillingMilestone("code-587", "label-872");
        assertEquals(BillingMilestoneStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        BillingMilestone item = BillingMilestones.newBillingMilestone("code-587", "label-872");
        try {
            item.moveTo(BillingMilestoneStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BillingMilestoneStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        BillingMilestone item = BillingMilestones.newBillingMilestone("code-587", "label-872");
        item.setStatus(BillingMilestoneStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BillingMilestoneStatus.IDLE), "move");
    }
}
