package com.acme.finance.fpna.allocation.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalAllocationProfileTest {
    @Test
    void startsInPlanned() {
        RegionalAllocationProfile item = RegionalAllocationProfiles.newRegionalAllocationProfile("code-147", "name-500");
        assertEquals(RegionalAllocationProfileStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        RegionalAllocationProfile item = RegionalAllocationProfiles.newRegionalAllocationProfile("code-147", "name-500");
        try {
            item.moveTo(RegionalAllocationProfileStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalAllocationProfileStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        RegionalAllocationProfile item = RegionalAllocationProfiles.newRegionalAllocationProfile("code-147", "name-500");
        item.setStatus(RegionalAllocationProfileStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalAllocationProfileStatus.PLANNED), "move");
    }
}
