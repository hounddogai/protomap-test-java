package com.acme.finance.investor.nav.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavAdjustmentTest {
    @Test
    void startsInProposed() {
        NavAdjustment item = NavAdjustments.newNavAdjustment("code-624", "label-89");
        assertEquals(NavAdjustmentStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        NavAdjustment item = NavAdjustments.newNavAdjustment("code-624", "label-89");
        try {
            item.moveTo(NavAdjustmentStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NavAdjustmentStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        NavAdjustment item = NavAdjustments.newNavAdjustment("code-624", "label-89");
        item.setStatus(NavAdjustmentStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(NavAdjustmentStatus.PROPOSED), "move");
    }
}
