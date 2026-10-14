package com.acme.finance.investor.capitalcall.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultCapitalCallDraftTest {
    @Test
    void startsInDraft() {
        DefaultCapitalCallDraft item = DefaultCapitalCallDrafts.newDefaultCapitalCallDraft("code-250", "name-667");
        assertEquals(DefaultCapitalCallDraftStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        DefaultCapitalCallDraft item = DefaultCapitalCallDrafts.newDefaultCapitalCallDraft("code-250", "name-667");
        try {
            item.moveTo(DefaultCapitalCallDraftStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultCapitalCallDraftStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        DefaultCapitalCallDraft item = DefaultCapitalCallDrafts.newDefaultCapitalCallDraft("code-250", "name-667");
        item.setStatus(DefaultCapitalCallDraftStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultCapitalCallDraftStatus.DRAFT), "move");
    }
}
