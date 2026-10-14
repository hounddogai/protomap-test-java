package com.acme.finance.closeops.elimination.eliminationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingEliminationRollupTest {
    @Test
    void startsInRequested() {
        RollingEliminationRollup item = RollingEliminationRollups.newRollingEliminationRollup("code-73", "name-885");
        assertEquals(RollingEliminationRollupStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        RollingEliminationRollup item = RollingEliminationRollups.newRollingEliminationRollup("code-73", "name-885");
        try {
            item.moveTo(RollingEliminationRollupStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingEliminationRollupStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        RollingEliminationRollup item = RollingEliminationRollups.newRollingEliminationRollup("code-73", "name-885");
        item.setStatus(RollingEliminationRollupStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingEliminationRollupStatus.REQUESTED), "move");
    }
}
