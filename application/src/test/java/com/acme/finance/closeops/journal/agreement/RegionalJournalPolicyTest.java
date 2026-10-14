package com.acme.finance.closeops.journal.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalJournalPolicyTest {
    @Test
    void startsInPlanned() {
        RegionalJournalPolicy item = RegionalJournalPolicies.newRegionalJournalPolicy("code-208", "name-568");
        assertEquals(RegionalJournalPolicyStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        RegionalJournalPolicy item = RegionalJournalPolicies.newRegionalJournalPolicy("code-208", "name-568");
        try {
            item.moveTo(RegionalJournalPolicyStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalJournalPolicyStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        RegionalJournalPolicy item = RegionalJournalPolicies.newRegionalJournalPolicy("code-208", "name-568");
        item.setStatus(RegionalJournalPolicyStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalJournalPolicyStatus.PLANNED), "move");
    }
}
