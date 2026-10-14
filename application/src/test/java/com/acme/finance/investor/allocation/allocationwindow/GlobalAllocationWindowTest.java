package com.acme.finance.investor.allocation.allocationwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalAllocationWindowTest {
    @Test
    void startsInDraft() {
        GlobalAllocationWindow item = GlobalAllocationWindows.newGlobalAllocationWindow("code-252", "label-172");
        assertEquals(GlobalAllocationWindowStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        GlobalAllocationWindow item = GlobalAllocationWindows.newGlobalAllocationWindow("code-252", "label-172");
        try {
            item.moveTo(GlobalAllocationWindowStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalAllocationWindowStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        GlobalAllocationWindow item = GlobalAllocationWindows.newGlobalAllocationWindow("code-252", "label-172");
        item.setStatus(GlobalAllocationWindowStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalAllocationWindowStatus.DRAFT), "move");
    }
}
