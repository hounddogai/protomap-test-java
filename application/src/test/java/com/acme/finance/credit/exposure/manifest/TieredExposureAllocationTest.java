package com.acme.finance.credit.exposure.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredExposureAllocationTest {
    @Test
    void startsInRequested() {
        TieredExposureAllocation item = TieredExposureAllocations.newTieredExposureAllocation("code-267", "name-453");
        assertEquals(TieredExposureAllocationStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        TieredExposureAllocation item = TieredExposureAllocations.newTieredExposureAllocation("code-267", "name-453");
        try {
            item.moveTo(TieredExposureAllocationStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredExposureAllocationStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        TieredExposureAllocation item = TieredExposureAllocations.newTieredExposureAllocation("code-267", "name-453");
        item.setStatus(TieredExposureAllocationStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredExposureAllocationStatus.REQUESTED), "move");
    }
}
