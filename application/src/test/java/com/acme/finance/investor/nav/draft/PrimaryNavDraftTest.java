package com.acme.finance.investor.nav.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryNavDraftTest {
    @Test
    void startsInCreated() {
        PrimaryNavDraft item = PrimaryNavDrafts.newPrimaryNavDraft("code-599", "title-155");
        assertEquals(PrimaryNavDraftStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        PrimaryNavDraft item = PrimaryNavDrafts.newPrimaryNavDraft("code-599", "title-155");
        try {
            item.moveTo(PrimaryNavDraftStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryNavDraftStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PrimaryNavDraft item = PrimaryNavDrafts.newPrimaryNavDraft("code-599", "title-155");
        item.setStatus(PrimaryNavDraftStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryNavDraftStatus.CREATED), "move");
    }
}
