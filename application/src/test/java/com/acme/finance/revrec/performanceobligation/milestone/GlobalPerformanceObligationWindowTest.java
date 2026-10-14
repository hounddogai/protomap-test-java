package com.acme.finance.revrec.performanceobligation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalPerformanceObligationWindowTest {
    @Test
    void startsInCreated() {
        GlobalPerformanceObligationWindow item = GlobalPerformanceObligationWindows.newGlobalPerformanceObligationWindow("code-357", "name-2");
        assertEquals(GlobalPerformanceObligationWindowStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        GlobalPerformanceObligationWindow item = GlobalPerformanceObligationWindows.newGlobalPerformanceObligationWindow("code-357", "name-2");
        try {
            item.moveTo(GlobalPerformanceObligationWindowStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalPerformanceObligationWindowStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        GlobalPerformanceObligationWindow item = GlobalPerformanceObligationWindows.newGlobalPerformanceObligationWindow("code-357", "name-2");
        item.setStatus(GlobalPerformanceObligationWindowStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalPerformanceObligationWindowStatus.CREATED), "move");
    }
}
