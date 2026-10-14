package com.acme.finance.regreport.statutoryreturn.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnDraftTest {
    @Test
    void startsInOpen() {
        StatutoryReturnDraft item = StatutoryReturnDrafts.newStatutoryReturnDraft("code-496", "label-633");
        assertEquals(StatutoryReturnDraftStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        StatutoryReturnDraft item = StatutoryReturnDrafts.newStatutoryReturnDraft("code-496", "label-633");
        try {
            item.moveTo(StatutoryReturnDraftStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StatutoryReturnDraftStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        StatutoryReturnDraft item = StatutoryReturnDrafts.newStatutoryReturnDraft("code-496", "label-633");
        item.setStatus(StatutoryReturnDraftStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StatutoryReturnDraftStatus.OPEN), "move");
    }
}
