package com.acme.finance.closeops.periodclose.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualPeriodCloseTierTest {
    @Test
    void startsInRequested() {
        ManualPeriodCloseTier item = ManualPeriodCloseTiers.newManualPeriodCloseTier("code-678", "name-349");
        assertEquals(ManualPeriodCloseTierStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        ManualPeriodCloseTier item = ManualPeriodCloseTiers.newManualPeriodCloseTier("code-678", "name-349");
        try {
            item.moveTo(ManualPeriodCloseTierStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualPeriodCloseTierStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ManualPeriodCloseTier item = ManualPeriodCloseTiers.newManualPeriodCloseTier("code-678", "name-349");
        item.setStatus(ManualPeriodCloseTierStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualPeriodCloseTierStatus.REQUESTED), "move");
    }
}
