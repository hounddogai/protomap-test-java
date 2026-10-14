package com.acme.finance.credit.covenant.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantDraftTest {
    @Test
    void startsInOpen() {
        CovenantDraft item = CovenantDrafts.newCovenantDraft("code-698", "title-775");
        assertEquals(CovenantDraftStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        CovenantDraft item = CovenantDrafts.newCovenantDraft("code-698", "title-775");
        try {
            item.moveTo(CovenantDraftStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CovenantDraftStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CovenantDraft item = CovenantDrafts.newCovenantDraft("code-698", "title-775");
        item.setStatus(CovenantDraftStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CovenantDraftStatus.OPEN), "move");
    }
}
