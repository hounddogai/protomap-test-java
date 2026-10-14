package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementEntryTest {
    @Test
    void startsInDraft() {
        BankStatementEntry item = BankStatementEntries.newBankStatementEntry("code-685", "title-267");
        assertEquals(BankStatementEntryStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        BankStatementEntry item = BankStatementEntries.newBankStatementEntry("code-685", "title-267");
        try {
            item.moveTo(BankStatementEntryStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BankStatementEntryStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        BankStatementEntry item = BankStatementEntries.newBankStatementEntry("code-685", "title-267");
        item.setStatus(BankStatementEntryStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BankStatementEntryStatus.DRAFT), "move");
    }
}
