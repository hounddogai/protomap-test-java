package com.acme.finance.investor.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationWindowTest {
    @Test
    void startsInProposed() {
        AllocationWindow item = AllocationWindows.newAllocationWindow("code-613", "name-867");
        assertEquals(AllocationWindowStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        AllocationWindow item = AllocationWindows.newAllocationWindow("code-613", "name-867");
        try {
            item.moveTo(AllocationWindowStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationWindowStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        AllocationWindow item = AllocationWindows.newAllocationWindow("code-613", "name-867");
        item.setStatus(AllocationWindowStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationWindowStatus.PROPOSED), "move");
    }
}
