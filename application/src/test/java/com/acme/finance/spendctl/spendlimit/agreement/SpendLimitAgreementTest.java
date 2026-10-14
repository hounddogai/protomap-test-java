package com.acme.finance.spendctl.spendlimit.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitAgreementTest {
    @Test
    void startsInDraft() {
        SpendLimitAgreement item = SpendLimitAgreements.newSpendLimitAgreement("code-216", "label-100");
        assertEquals(SpendLimitAgreementStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        SpendLimitAgreement item = SpendLimitAgreements.newSpendLimitAgreement("code-216", "label-100");
        try {
            item.moveTo(SpendLimitAgreementStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SpendLimitAgreementStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        SpendLimitAgreement item = SpendLimitAgreements.newSpendLimitAgreement("code-216", "label-100");
        item.setStatus(SpendLimitAgreementStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SpendLimitAgreementStatus.DRAFT), "move");
    }
}
