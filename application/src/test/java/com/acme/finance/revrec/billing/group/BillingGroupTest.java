package com.acme.finance.revrec.billing.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingGroupTest {
    @Test
    void startsInIdle() {
        BillingGroup item = BillingGroups.newBillingGroup("code-357", "title-923");
        assertEquals(BillingGroupStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        BillingGroup item = BillingGroups.newBillingGroup("code-357", "title-923");
        try {
            item.moveTo(BillingGroupStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BillingGroupStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        BillingGroup item = BillingGroups.newBillingGroup("code-357", "title-923");
        item.setStatus(BillingGroupStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BillingGroupStatus.IDLE), "move");
    }
}
