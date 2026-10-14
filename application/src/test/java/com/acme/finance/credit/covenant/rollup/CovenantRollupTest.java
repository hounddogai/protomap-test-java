package com.acme.finance.credit.covenant.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantRollupTest {
    @Test
    void startsInOpen() {
        CovenantRollup item = CovenantRollups.newCovenantRollup("code-350", "name-658");
        assertEquals(CovenantRollupStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        CovenantRollup item = CovenantRollups.newCovenantRollup("code-350", "name-658");
        try {
            item.moveTo(CovenantRollupStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CovenantRollupStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CovenantRollup item = CovenantRollups.newCovenantRollup("code-350", "name-658");
        item.setStatus(CovenantRollupStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CovenantRollupStatus.OPEN), "move");
    }
}
