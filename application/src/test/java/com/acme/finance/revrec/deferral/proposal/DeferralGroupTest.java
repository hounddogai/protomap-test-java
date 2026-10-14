package com.acme.finance.revrec.deferral.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralGroupTest {
    @Test
    void startsInIdle() {
        DeferralGroup item = DeferralGroups.newDeferralGroup("code-109", "name-22");
        assertEquals(DeferralGroupStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        DeferralGroup item = DeferralGroups.newDeferralGroup("code-109", "name-22");
        try {
            item.moveTo(DeferralGroupStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DeferralGroupStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        DeferralGroup item = DeferralGroups.newDeferralGroup("code-109", "name-22");
        item.setStatus(DeferralGroupStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DeferralGroupStatus.IDLE), "move");
    }
}
