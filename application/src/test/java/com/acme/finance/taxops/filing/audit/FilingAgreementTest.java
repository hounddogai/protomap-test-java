package com.acme.finance.taxops.filing.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingAgreementTest {
    @Test
    void startsInNew() {
        FilingAgreement item = FilingAgreements.newFilingAgreement("code-693", "label-217");
        assertEquals(FilingAgreementStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        FilingAgreement item = FilingAgreements.newFilingAgreement("code-693", "label-217");
        try {
            item.moveTo(FilingAgreementStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingAgreementStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        FilingAgreement item = FilingAgreements.newFilingAgreement("code-693", "label-217");
        item.setStatus(FilingAgreementStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingAgreementStatus.NEW), "move");
    }
}
