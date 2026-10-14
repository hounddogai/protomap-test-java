package com.acme.finance.revrec.deferral.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralAgreementTest {
    @Test
    void startsInIdle() {
        DeferralAgreement item = DeferralAgreements.newDeferralAgreement("code-439", "name-491");
        assertEquals(DeferralAgreementStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        DeferralAgreement item = DeferralAgreements.newDeferralAgreement("code-439", "name-491");
        try {
            item.moveTo(DeferralAgreementStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DeferralAgreementStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        DeferralAgreement item = DeferralAgreements.newDeferralAgreement("code-439", "name-491");
        item.setStatus(DeferralAgreementStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DeferralAgreementStatus.IDLE), "move");
    }
}
