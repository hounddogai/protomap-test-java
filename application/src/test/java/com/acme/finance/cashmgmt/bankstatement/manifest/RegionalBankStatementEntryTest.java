package com.acme.finance.cashmgmt.bankstatement.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalBankStatementEntryTest {
    @Test
    void startsInNew() {
        RegionalBankStatementEntry item = RegionalBankStatementEntries.newRegionalBankStatementEntry("code-469", "name-787");
        assertEquals(RegionalBankStatementEntryStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        RegionalBankStatementEntry item = RegionalBankStatementEntries.newRegionalBankStatementEntry("code-469", "name-787");
        try {
            item.moveTo(RegionalBankStatementEntryStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalBankStatementEntryStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        RegionalBankStatementEntry item = RegionalBankStatementEntries.newRegionalBankStatementEntry("code-469", "name-787");
        item.setStatus(RegionalBankStatementEntryStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalBankStatementEntryStatus.NEW), "move");
    }
}
