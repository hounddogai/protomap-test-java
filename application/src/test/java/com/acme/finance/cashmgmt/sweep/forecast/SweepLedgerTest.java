package com.acme.finance.cashmgmt.sweep.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepLedgerTest {
    @Test
    void startsInRequested() {
        SweepLedger item = SweepLedgers.newSweepLedger("code-110", "label-849");
        assertEquals(SweepLedgerStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        SweepLedger item = SweepLedgers.newSweepLedger("code-110", "label-849");
        try {
            item.moveTo(SweepLedgerStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SweepLedgerStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        SweepLedger item = SweepLedgers.newSweepLedger("code-110", "label-849");
        item.setStatus(SweepLedgerStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SweepLedgerStatus.REQUESTED), "move");
    }
}
