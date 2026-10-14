package com.acme.finance.revrec.performanceobligation.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingPerformanceObligationEntryTest {
    @Test
    void startsInRequested() {
        PendingPerformanceObligationEntry item = PendingPerformanceObligationEntries.newPendingPerformanceObligationEntry("code-800", "name-170");
        assertEquals(PendingPerformanceObligationEntryStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        PendingPerformanceObligationEntry item = PendingPerformanceObligationEntries.newPendingPerformanceObligationEntry("code-800", "name-170");
        try {
            item.moveTo(PendingPerformanceObligationEntryStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingPerformanceObligationEntryStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PendingPerformanceObligationEntry item = PendingPerformanceObligationEntries.newPendingPerformanceObligationEntry("code-800", "name-170");
        item.setStatus(PendingPerformanceObligationEntryStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingPerformanceObligationEntryStatus.REQUESTED), "move");
    }
}
