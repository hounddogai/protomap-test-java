package com.acme.finance.taxops.provision.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientProvisionCycleTest {
    @Test
    void startsInIdle() {
        LenientProvisionCycle item = LenientProvisionCycles.newLenientProvisionCycle("code-433", "name-763");
        assertEquals(LenientProvisionCycleStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        LenientProvisionCycle item = LenientProvisionCycles.newLenientProvisionCycle("code-433", "name-763");
        try {
            item.moveTo(LenientProvisionCycleStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientProvisionCycleStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        LenientProvisionCycle item = LenientProvisionCycles.newLenientProvisionCycle("code-433", "name-763");
        item.setStatus(LenientProvisionCycleStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientProvisionCycleStatus.IDLE), "move");
    }
}
