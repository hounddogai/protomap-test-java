package com.acme.finance.regreport.statutoryreturn.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictStatutoryReturnDraftTest {
    @Test
    void startsInDraft() {
        StrictStatutoryReturnDraft item = StrictStatutoryReturnDrafts.newStrictStatutoryReturnDraft("code-289", "name-416");
        assertEquals(StrictStatutoryReturnDraftStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        StrictStatutoryReturnDraft item = StrictStatutoryReturnDrafts.newStrictStatutoryReturnDraft("code-289", "name-416");
        try {
            item.moveTo(StrictStatutoryReturnDraftStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictStatutoryReturnDraftStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        StrictStatutoryReturnDraft item = StrictStatutoryReturnDrafts.newStrictStatutoryReturnDraft("code-289", "name-416");
        item.setStatus(StrictStatutoryReturnDraftStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictStatutoryReturnDraftStatus.DRAFT), "move");
    }
}
