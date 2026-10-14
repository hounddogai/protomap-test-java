package com.acme.finance.taxops.filing.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingWindowTest {
    @Test
    void startsInIdle() {
        FilingWindow item = FilingWindows.newFilingWindow("code-405", "label-24");
        assertEquals(FilingWindowStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        FilingWindow item = FilingWindows.newFilingWindow("code-405", "label-24");
        try {
            item.moveTo(FilingWindowStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingWindowStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        FilingWindow item = FilingWindows.newFilingWindow("code-405", "label-24");
        item.setStatus(FilingWindowStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingWindowStatus.IDLE), "move");
    }
}
