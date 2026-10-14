package com.acme.finance.taxops.withholding.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingAgreementTest {
    @Test
    void startsInRequested() {
        WithholdingAgreement item = WithholdingAgreements.newWithholdingAgreement("code-414", "name-330");
        assertEquals(WithholdingAgreementStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        WithholdingAgreement item = WithholdingAgreements.newWithholdingAgreement("code-414", "name-330");
        try {
            item.moveTo(WithholdingAgreementStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WithholdingAgreementStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        WithholdingAgreement item = WithholdingAgreements.newWithholdingAgreement("code-414", "name-330");
        item.setStatus(WithholdingAgreementStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WithholdingAgreementStatus.REQUESTED), "move");
    }
}
