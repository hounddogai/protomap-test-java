package com.acme.finance.closeops.journal.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalNoticeTest {
    @Test
    void startsInDraft() {
        JournalNotice item = JournalNotices.newJournalNotice("code-483", "title-70");
        assertEquals(JournalNoticeStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        JournalNotice item = JournalNotices.newJournalNotice("code-483", "title-70");
        try {
            item.moveTo(JournalNoticeStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(JournalNoticeStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        JournalNotice item = JournalNotices.newJournalNotice("code-483", "title-70");
        item.setStatus(JournalNoticeStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(JournalNoticeStatus.DRAFT), "move");
    }
}
