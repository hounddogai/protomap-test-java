package com.acme.finance.credit.covenant.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingCovenantCycleTest {
    @Test
    void startsInProposed() {
        RollingCovenantCycle item = RollingCovenantCycles.newRollingCovenantCycle("code-643", "name-648");
        assertEquals(RollingCovenantCycleStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        RollingCovenantCycle item = RollingCovenantCycles.newRollingCovenantCycle("code-643", "name-648");
        try {
            item.moveTo(RollingCovenantCycleStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingCovenantCycleStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        RollingCovenantCycle item = RollingCovenantCycles.newRollingCovenantCycle("code-643", "name-648");
        item.setStatus(RollingCovenantCycleStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingCovenantCycleStatus.PROPOSED), "move");
    }
}
