package com.acme.finance.cashmgmt.bankstatement.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingBankStatementEntryTest {
    @Test
    void startsInRequested() {
        PendingBankStatementEntry item = PendingBankStatementEntries.newPendingBankStatementEntry("code-933", "name-490");
        assertEquals(PendingBankStatementEntryStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        PendingBankStatementEntry item = PendingBankStatementEntries.newPendingBankStatementEntry("code-933", "name-490");
        try {
            item.moveTo(PendingBankStatementEntryStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingBankStatementEntryStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PendingBankStatementEntry item = PendingBankStatementEntries.newPendingBankStatementEntry("code-933", "name-490");
        item.setStatus(PendingBankStatementEntryStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingBankStatementEntryStatus.REQUESTED), "move");
    }
}
