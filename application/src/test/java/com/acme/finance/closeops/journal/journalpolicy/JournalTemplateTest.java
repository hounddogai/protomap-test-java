package com.acme.finance.closeops.journal.journalpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalTemplateTest {
    @Test
    void startsInDraft() {
        JournalTemplate item = JournalTemplates.newJournalTemplate("code-136", "name-732");
        assertEquals(JournalTemplateStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        JournalTemplate item = JournalTemplates.newJournalTemplate("code-136", "name-732");
        try {
            item.moveTo(JournalTemplateStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(JournalTemplateStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        JournalTemplate item = JournalTemplates.newJournalTemplate("code-136", "name-732");
        item.setStatus(JournalTemplateStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(JournalTemplateStatus.DRAFT), "move");
    }
}
