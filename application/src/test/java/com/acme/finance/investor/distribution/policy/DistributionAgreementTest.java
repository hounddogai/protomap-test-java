package com.acme.finance.investor.distribution.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionAgreementTest {
    @Test
    void startsInDraft() {
        DistributionAgreement item = DistributionAgreements.newDistributionAgreement("code-145", "label-808");
        assertEquals(DistributionAgreementStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        DistributionAgreement item = DistributionAgreements.newDistributionAgreement("code-145", "label-808");
        try {
            item.moveTo(DistributionAgreementStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DistributionAgreementStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        DistributionAgreement item = DistributionAgreements.newDistributionAgreement("code-145", "label-808");
        item.setStatus(DistributionAgreementStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DistributionAgreementStatus.DRAFT), "move");
    }
}
