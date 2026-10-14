package com.acme.finance.fpna.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationWindowTest {
    @Test
    void startsInPlanned() {
        AllocationWindow item = AllocationWindows.newAllocationWindow("code-149", "title-192");
        assertEquals(AllocationWindowStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        AllocationWindow item = AllocationWindows.newAllocationWindow("code-149", "title-192");
        try {
            item.moveTo(AllocationWindowStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationWindowStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        AllocationWindow item = AllocationWindows.newAllocationWindow("code-149", "title-192");
        item.setStatus(AllocationWindowStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationWindowStatus.PLANNED), "move");
    }
}
