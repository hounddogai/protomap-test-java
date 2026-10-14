package com.acme.finance.investor.capitalcall.callcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalCapitalCallCycleTest {
    @Test
    void startsInPlanned() {
        RegionalCapitalCallCycle item = RegionalCapitalCallCycles.newRegionalCapitalCallCycle("code-332", "name-87");
        assertEquals(RegionalCapitalCallCycleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        RegionalCapitalCallCycle item = RegionalCapitalCallCycles.newRegionalCapitalCallCycle("code-332", "name-87");
        try {
            item.moveTo(RegionalCapitalCallCycleStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalCapitalCallCycleStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        RegionalCapitalCallCycle item = RegionalCapitalCallCycles.newRegionalCapitalCallCycle("code-332", "name-87");
        item.setStatus(RegionalCapitalCallCycleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalCapitalCallCycleStatus.PLANNED), "move");
    }
}
