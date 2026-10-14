package com.acme.finance.fpna.allocation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualAllocationOverrideTest {
    @Test
    void startsInRequested() {
        ManualAllocationOverride item = ManualAllocationOverrides.newManualAllocationOverride("code-832", "name-78");
        assertEquals(ManualAllocationOverrideStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        ManualAllocationOverride item = ManualAllocationOverrides.newManualAllocationOverride("code-832", "name-78");
        try {
            item.moveTo(ManualAllocationOverrideStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualAllocationOverrideStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ManualAllocationOverride item = ManualAllocationOverrides.newManualAllocationOverride("code-832", "name-78");
        item.setStatus(ManualAllocationOverrideStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualAllocationOverrideStatus.REQUESTED), "move");
    }
}
