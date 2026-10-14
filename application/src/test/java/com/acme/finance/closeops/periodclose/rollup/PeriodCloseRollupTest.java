package com.acme.finance.closeops.periodclose.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseRollupTest {
    @Test
    void startsInRequested() {
        PeriodCloseRollup item = PeriodCloseRollups.newPeriodCloseRollup("code-939", "name-8");
        assertEquals(PeriodCloseRollupStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        PeriodCloseRollup item = PeriodCloseRollups.newPeriodCloseRollup("code-939", "name-8");
        try {
            item.moveTo(PeriodCloseRollupStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PeriodCloseRollupStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PeriodCloseRollup item = PeriodCloseRollups.newPeriodCloseRollup("code-939", "name-8");
        item.setStatus(PeriodCloseRollupStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PeriodCloseRollupStatus.REQUESTED), "move");
    }
}
