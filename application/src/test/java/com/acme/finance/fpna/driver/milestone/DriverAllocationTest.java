package com.acme.finance.fpna.driver.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverAllocationTest {
    @Test
    void startsInIdle() {
        DriverAllocation item = DriverAllocations.newDriverAllocation("code-356", "name-213");
        assertEquals(DriverAllocationStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        DriverAllocation item = DriverAllocations.newDriverAllocation("code-356", "name-213");
        try {
            item.moveTo(DriverAllocationStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DriverAllocationStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        DriverAllocation item = DriverAllocations.newDriverAllocation("code-356", "name-213");
        item.setStatus(DriverAllocationStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DriverAllocationStatus.IDLE), "move");
    }
}
