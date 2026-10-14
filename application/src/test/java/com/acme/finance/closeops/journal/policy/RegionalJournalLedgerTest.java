package com.acme.finance.closeops.journal.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalJournalLedgerTest {
    @Test
    void startsInProposed() {
        RegionalJournalLedger item = RegionalJournalLedgers.newRegionalJournalLedger("code-19", "title-43");
        assertEquals(RegionalJournalLedgerStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        RegionalJournalLedger item = RegionalJournalLedgers.newRegionalJournalLedger("code-19", "title-43");
        try {
            item.moveTo(RegionalJournalLedgerStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalJournalLedgerStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        RegionalJournalLedger item = RegionalJournalLedgers.newRegionalJournalLedger("code-19", "title-43");
        item.setStatus(RegionalJournalLedgerStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalJournalLedgerStatus.PROPOSED), "move");
    }
}
