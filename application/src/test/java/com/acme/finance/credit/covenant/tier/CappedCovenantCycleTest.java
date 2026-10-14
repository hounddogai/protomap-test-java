package com.acme.finance.credit.covenant.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedCovenantCycleTest {
    @Test
    void startsInOpen() {
        CappedCovenantCycle item = CappedCovenantCycles.newCappedCovenantCycle("code-398", "title-238");
        assertEquals(CappedCovenantCycleStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        CappedCovenantCycle item = CappedCovenantCycles.newCappedCovenantCycle("code-398", "title-238");
        try {
            item.moveTo(CappedCovenantCycleStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedCovenantCycleStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CappedCovenantCycle item = CappedCovenantCycles.newCappedCovenantCycle("code-398", "title-238");
        item.setStatus(CappedCovenantCycleStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedCovenantCycleStatus.OPEN), "move");
    }
}
