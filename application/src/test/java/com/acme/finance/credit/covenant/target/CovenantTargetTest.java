package com.acme.finance.credit.covenant.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantTargetTest {
    @Test
    void startsInProposed() {
        CovenantTarget item = CovenantTargets.newCovenantTarget("code-171", "name-607");
        assertEquals(CovenantTargetStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        CovenantTarget item = CovenantTargets.newCovenantTarget("code-171", "name-607");
        try {
            item.moveTo(CovenantTargetStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CovenantTargetStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        CovenantTarget item = CovenantTargets.newCovenantTarget("code-171", "name-607");
        item.setStatus(CovenantTargetStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(CovenantTargetStatus.PROPOSED), "move");
    }
}
