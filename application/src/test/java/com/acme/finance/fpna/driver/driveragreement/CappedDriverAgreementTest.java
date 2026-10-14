package com.acme.finance.fpna.driver.driveragreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedDriverAgreementTest {
    @Test
    void startsInRequested() {
        CappedDriverAgreement item = CappedDriverAgreements.newCappedDriverAgreement("code-156", "title-24");
        assertEquals(CappedDriverAgreementStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        CappedDriverAgreement item = CappedDriverAgreements.newCappedDriverAgreement("code-156", "title-24");
        try {
            item.moveTo(CappedDriverAgreementStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedDriverAgreementStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        CappedDriverAgreement item = CappedDriverAgreements.newCappedDriverAgreement("code-156", "title-24");
        item.setStatus(CappedDriverAgreementStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedDriverAgreementStatus.REQUESTED), "move");
    }
}
