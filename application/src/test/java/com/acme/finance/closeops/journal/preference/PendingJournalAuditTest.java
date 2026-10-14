package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingJournalAuditTest {
    @Test
    void startsInRequested() {
        PendingJournalAudit item = PendingJournalAudits.newPendingJournalAudit("code-835", "name-416");
        assertEquals(PendingJournalAuditStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        PendingJournalAudit item = PendingJournalAudits.newPendingJournalAudit("code-835", "name-416");
        try {
            item.moveTo(PendingJournalAuditStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingJournalAuditStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PendingJournalAudit item = PendingJournalAudits.newPendingJournalAudit("code-835", "name-416");
        item.setStatus(PendingJournalAuditStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingJournalAuditStatus.REQUESTED), "move");
    }
}
