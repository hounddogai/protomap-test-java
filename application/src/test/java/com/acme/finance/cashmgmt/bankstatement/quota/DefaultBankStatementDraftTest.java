package com.acme.finance.cashmgmt.bankstatement.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultBankStatementDraftTest {
    @Test
    void startsInCreated() {
        DefaultBankStatementDraft item = DefaultBankStatementDrafts.newDefaultBankStatementDraft("code-683", "name-266");
        assertEquals(DefaultBankStatementDraftStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        DefaultBankStatementDraft item = DefaultBankStatementDrafts.newDefaultBankStatementDraft("code-683", "name-266");
        try {
            item.moveTo(DefaultBankStatementDraftStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultBankStatementDraftStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        DefaultBankStatementDraft item = DefaultBankStatementDrafts.newDefaultBankStatementDraft("code-683", "name-266");
        item.setStatus(DefaultBankStatementDraftStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultBankStatementDraftStatus.CREATED), "move");
    }
}
