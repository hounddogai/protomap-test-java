package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationWindowTest {
    @Test
    void startsInProposed() {
        PerformanceObligationWindow item = PerformanceObligationWindows.newPerformanceObligationWindow("code-35", "name-520");
        assertEquals(PerformanceObligationWindowStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        PerformanceObligationWindow item = PerformanceObligationWindows.newPerformanceObligationWindow("code-35", "name-520");
        try {
            item.moveTo(PerformanceObligationWindowStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PerformanceObligationWindowStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PerformanceObligationWindow item = PerformanceObligationWindows.newPerformanceObligationWindow("code-35", "name-520");
        item.setStatus(PerformanceObligationWindowStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PerformanceObligationWindowStatus.PROPOSED), "move");
    }
}
