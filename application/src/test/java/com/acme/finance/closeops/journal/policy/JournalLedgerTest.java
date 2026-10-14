package com.acme.finance.closeops.journal.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalLedgerTest {
    @Test
    void startsInIdle() {
        JournalLedger item = JournalLedgers.newJournalLedger("code-365", "label-748");
        assertEquals(JournalLedgerStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        JournalLedger item = JournalLedgers.newJournalLedger("code-365", "label-748");
        try {
            item.moveTo(JournalLedgerStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(JournalLedgerStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        JournalLedger item = JournalLedgers.newJournalLedger("code-365", "label-748");
        item.setStatus(JournalLedgerStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(JournalLedgerStatus.IDLE), "move");
    }
}
