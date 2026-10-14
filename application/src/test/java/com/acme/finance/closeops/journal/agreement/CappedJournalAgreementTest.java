package com.acme.finance.closeops.journal.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedJournalAgreementTest {
    @Test
    void startsInDraft() {
        CappedJournalAgreement item = CappedJournalAgreements.newCappedJournalAgreement("code-216", "label-784");
        assertEquals(CappedJournalAgreementStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        CappedJournalAgreement item = CappedJournalAgreements.newCappedJournalAgreement("code-216", "label-784");
        try {
            item.moveTo(CappedJournalAgreementStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedJournalAgreementStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        CappedJournalAgreement item = CappedJournalAgreements.newCappedJournalAgreement("code-216", "label-784");
        item.setStatus(CappedJournalAgreementStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedJournalAgreementStatus.DRAFT), "move");
    }
}
