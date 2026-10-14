package com.acme.finance.regreport.statutoryreturn.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientStatutoryReturnAgreementTest {
    @Test
    void startsInProposed() {
        LenientStatutoryReturnAgreement item = LenientStatutoryReturnAgreements.newLenientStatutoryReturnAgreement("code-812", "name-890");
        assertEquals(LenientStatutoryReturnAgreementStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        LenientStatutoryReturnAgreement item = LenientStatutoryReturnAgreements.newLenientStatutoryReturnAgreement("code-812", "name-890");
        try {
            item.moveTo(LenientStatutoryReturnAgreementStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientStatutoryReturnAgreementStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        LenientStatutoryReturnAgreement item = LenientStatutoryReturnAgreements.newLenientStatutoryReturnAgreement("code-812", "name-890");
        item.setStatus(LenientStatutoryReturnAgreementStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientStatutoryReturnAgreementStatus.PROPOSED), "move");
    }
}
