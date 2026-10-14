package com.acme.finance.investor.capitalcall.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallDraftTest {
    @Test
    void startsInOpen() {
        CapitalCallDraft item = CapitalCallDrafts.newCapitalCallDraft("code-222", "name-784");
        assertEquals(CapitalCallDraftStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        CapitalCallDraft item = CapitalCallDrafts.newCapitalCallDraft("code-222", "name-784");
        try {
            item.moveTo(CapitalCallDraftStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CapitalCallDraftStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CapitalCallDraft item = CapitalCallDrafts.newCapitalCallDraft("code-222", "name-784");
        item.setStatus(CapitalCallDraftStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CapitalCallDraftStatus.OPEN), "move");
    }
}
