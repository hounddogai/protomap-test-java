package com.acme.finance.closeops.journal.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingJournalAgreementTest {
    @Test
    void startsInPlanned() {
        RollingJournalAgreement item = RollingJournalAgreements.newRollingJournalAgreement("code-800", "label-306");
        assertEquals(RollingJournalAgreementStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        RollingJournalAgreement item = RollingJournalAgreements.newRollingJournalAgreement("code-800", "label-306");
        try {
            item.moveTo(RollingJournalAgreementStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingJournalAgreementStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        RollingJournalAgreement item = RollingJournalAgreements.newRollingJournalAgreement("code-800", "label-306");
        item.setStatus(RollingJournalAgreementStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingJournalAgreementStatus.PLANNED), "move");
    }
}
