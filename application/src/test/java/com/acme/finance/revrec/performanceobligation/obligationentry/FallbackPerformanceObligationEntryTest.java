package com.acme.finance.revrec.performanceobligation.obligationentry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackPerformanceObligationEntryTest {
    @Test
    void startsInPlanned() {
        FallbackPerformanceObligationEntry item = FallbackPerformanceObligationEntries.newFallbackPerformanceObligationEntry("code-545", "label-526");
        assertEquals(FallbackPerformanceObligationEntryStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        FallbackPerformanceObligationEntry item = FallbackPerformanceObligationEntries.newFallbackPerformanceObligationEntry("code-545", "label-526");
        try {
            item.moveTo(FallbackPerformanceObligationEntryStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackPerformanceObligationEntryStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        FallbackPerformanceObligationEntry item = FallbackPerformanceObligationEntries.newFallbackPerformanceObligationEntry("code-545", "label-526");
        item.setStatus(FallbackPerformanceObligationEntryStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackPerformanceObligationEntryStatus.PLANNED), "move");
    }
}
