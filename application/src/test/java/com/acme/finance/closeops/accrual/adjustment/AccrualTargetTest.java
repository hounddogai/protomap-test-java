package com.acme.finance.closeops.accrual.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualTargetTest {
    @Test
    void startsInProposed() {
        AccrualTarget item = AccrualTargets.newAccrualTarget("code-886", "title-300");
        assertEquals(AccrualTargetStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        AccrualTarget item = AccrualTargets.newAccrualTarget("code-886", "title-300");
        try {
            item.moveTo(AccrualTargetStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AccrualTargetStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        AccrualTarget item = AccrualTargets.newAccrualTarget("code-886", "title-300");
        item.setStatus(AccrualTargetStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(AccrualTargetStatus.PROPOSED), "move");
    }
}
