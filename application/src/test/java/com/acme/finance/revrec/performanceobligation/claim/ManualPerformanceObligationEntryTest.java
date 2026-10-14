package com.acme.finance.revrec.performanceobligation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualPerformanceObligationEntryTest {
    @Test
    void startsInRequested() {
        ManualPerformanceObligationEntry item = ManualPerformanceObligationEntries.newManualPerformanceObligationEntry("code-502", "label-39");
        assertEquals(ManualPerformanceObligationEntryStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        ManualPerformanceObligationEntry item = ManualPerformanceObligationEntries.newManualPerformanceObligationEntry("code-502", "label-39");
        try {
            item.moveTo(ManualPerformanceObligationEntryStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualPerformanceObligationEntryStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ManualPerformanceObligationEntry item = ManualPerformanceObligationEntries.newManualPerformanceObligationEntry("code-502", "label-39");
        item.setStatus(ManualPerformanceObligationEntryStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualPerformanceObligationEntryStatus.REQUESTED), "move");
    }
}
