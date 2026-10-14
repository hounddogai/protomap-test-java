package com.acme.finance.fpna.driver.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverCycleTest {
    @Test
    void startsInRequested() {
        DriverCycle item = DriverCycles.newDriverCycle("code-924", "label-285");
        assertEquals(DriverCycleStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        DriverCycle item = DriverCycles.newDriverCycle("code-924", "label-285");
        try {
            item.moveTo(DriverCycleStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DriverCycleStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        DriverCycle item = DriverCycles.newDriverCycle("code-924", "label-285");
        item.setStatus(DriverCycleStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DriverCycleStatus.REQUESTED), "move");
    }
}
