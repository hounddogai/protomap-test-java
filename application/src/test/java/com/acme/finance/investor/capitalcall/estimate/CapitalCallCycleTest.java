package com.acme.finance.investor.capitalcall.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallCycleTest {
    @Test
    void startsInCreated() {
        CapitalCallCycle item = CapitalCallCycles.newCapitalCallCycle("code-592", "name-840");
        assertEquals(CapitalCallCycleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        CapitalCallCycle item = CapitalCallCycles.newCapitalCallCycle("code-592", "name-840");
        try {
            item.moveTo(CapitalCallCycleStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CapitalCallCycleStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        CapitalCallCycle item = CapitalCallCycles.newCapitalCallCycle("code-592", "name-840");
        item.setStatus(CapitalCallCycleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CapitalCallCycleStatus.CREATED), "move");
    }
}
