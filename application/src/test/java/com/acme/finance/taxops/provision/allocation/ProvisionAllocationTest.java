package com.acme.finance.taxops.provision.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionAllocationTest {
    @Test
    void startsInIdle() {
        ProvisionAllocation item = ProvisionAllocations.newProvisionAllocation("code-722", "title-953");
        assertEquals(ProvisionAllocationStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        ProvisionAllocation item = ProvisionAllocations.newProvisionAllocation("code-722", "title-953");
        try {
            item.moveTo(ProvisionAllocationStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ProvisionAllocationStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ProvisionAllocation item = ProvisionAllocations.newProvisionAllocation("code-722", "title-953");
        item.setStatus(ProvisionAllocationStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ProvisionAllocationStatus.IDLE), "move");
    }
}
