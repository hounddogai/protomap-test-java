package com.acme.finance.regreport.statutoryreturn.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnAgreementTest {
    @Test
    void startsInDraft() {
        StatutoryReturnAgreement item = StatutoryReturnAgreements.newStatutoryReturnAgreement("code-601", "title-697");
        assertEquals(StatutoryReturnAgreementStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        StatutoryReturnAgreement item = StatutoryReturnAgreements.newStatutoryReturnAgreement("code-601", "title-697");
        try {
            item.moveTo(StatutoryReturnAgreementStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StatutoryReturnAgreementStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        StatutoryReturnAgreement item = StatutoryReturnAgreements.newStatutoryReturnAgreement("code-601", "title-697");
        item.setStatus(StatutoryReturnAgreementStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StatutoryReturnAgreementStatus.DRAFT), "move");
    }
}
