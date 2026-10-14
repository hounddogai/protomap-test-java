package com.acme.finance.leasing.renewal.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalAgreementTest {
    @Test
    void startsInNew() {
        RenewalAgreement item = RenewalAgreements.newRenewalAgreement("code-445", "name-880");
        assertEquals(RenewalAgreementStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        RenewalAgreement item = RenewalAgreements.newRenewalAgreement("code-445", "name-880");
        try {
            item.moveTo(RenewalAgreementStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RenewalAgreementStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        RenewalAgreement item = RenewalAgreements.newRenewalAgreement("code-445", "name-880");
        item.setStatus(RenewalAgreementStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RenewalAgreementStatus.NEW), "move");
    }
}
