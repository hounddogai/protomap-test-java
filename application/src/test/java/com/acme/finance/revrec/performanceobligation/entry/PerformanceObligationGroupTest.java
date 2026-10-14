package com.acme.finance.revrec.performanceobligation.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationGroupTest {
    @Test
    void startsInRequested() {
        PerformanceObligationGroup item = PerformanceObligationGroups.newPerformanceObligationGroup("code-521", "name-603");
        assertEquals(PerformanceObligationGroupStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        PerformanceObligationGroup item = PerformanceObligationGroups.newPerformanceObligationGroup("code-521", "name-603");
        try {
            item.moveTo(PerformanceObligationGroupStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PerformanceObligationGroupStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PerformanceObligationGroup item = PerformanceObligationGroups.newPerformanceObligationGroup("code-521", "name-603");
        item.setStatus(PerformanceObligationGroupStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PerformanceObligationGroupStatus.REQUESTED), "move");
    }
}
