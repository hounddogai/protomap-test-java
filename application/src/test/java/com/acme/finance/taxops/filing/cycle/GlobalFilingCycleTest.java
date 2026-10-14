package com.acme.finance.taxops.filing.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalFilingCycleTest {
    @Test
    void startsInIdle() {
        GlobalFilingCycle item = GlobalFilingCycles.newGlobalFilingCycle("code-542", "name-798");
        assertEquals(GlobalFilingCycleStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        GlobalFilingCycle item = GlobalFilingCycles.newGlobalFilingCycle("code-542", "name-798");
        try {
            item.moveTo(GlobalFilingCycleStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalFilingCycleStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        GlobalFilingCycle item = GlobalFilingCycles.newGlobalFilingCycle("code-542", "name-798");
        item.setStatus(GlobalFilingCycleStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalFilingCycleStatus.IDLE), "move");
    }
}
