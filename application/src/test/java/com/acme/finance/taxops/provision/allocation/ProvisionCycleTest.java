package com.acme.finance.taxops.provision.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionCycleTest {
    @Test
    void startsInIdle() {
        ProvisionCycle item = ProvisionCycles.newProvisionCycle("code-682", "label-317");
        assertEquals(ProvisionCycleStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        ProvisionCycle item = ProvisionCycles.newProvisionCycle("code-682", "label-317");
        try {
            item.moveTo(ProvisionCycleStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ProvisionCycleStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ProvisionCycle item = ProvisionCycles.newProvisionCycle("code-682", "label-317");
        item.setStatus(ProvisionCycleStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ProvisionCycleStatus.IDLE), "move");
    }
}
