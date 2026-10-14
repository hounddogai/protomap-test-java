package com.acme.finance.leasing.renewal.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedRenewalAgreementTest {
    @Test
    void startsInProposed() {
        WeightedRenewalAgreement item = WeightedRenewalAgreements.newWeightedRenewalAgreement("code-192", "title-844");
        assertEquals(WeightedRenewalAgreementStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        WeightedRenewalAgreement item = WeightedRenewalAgreements.newWeightedRenewalAgreement("code-192", "title-844");
        try {
            item.moveTo(WeightedRenewalAgreementStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedRenewalAgreementStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        WeightedRenewalAgreement item = WeightedRenewalAgreements.newWeightedRenewalAgreement("code-192", "title-844");
        item.setStatus(WeightedRenewalAgreementStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedRenewalAgreementStatus.PROPOSED), "move");
    }
}
